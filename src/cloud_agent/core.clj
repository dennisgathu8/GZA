(ns cloud-agent.core
  (:gen-class)
  (:require [clojure.core.async :as async]
            [integrant.core :as ig]
            [clojure.tools.logging :as log]
            [cloud-agent.monitoring :as monitoring]
            [cloud-agent.analysis :as analysis]
            [cloud-agent.optimization :as optimization]
            [cloud-agent.governance :as governance]
            [cloud-agent.web]))

;; System Configuration
(def config
  {:agent/channels    {:buffer-size 10}
   :agent/monitoring  {:output-chan (ig/ref :agent/channels)
                       :providers ["AWS-Mock" "Azure-Mock"]
                       :poll-interval 2000}
   :agent/analysis    {:input-chan (ig/ref :agent/channels)
                       :output-chan (ig/ref :agent/channels)}
   :agent/optimization {:input-chan (ig/ref :agent/channels)
                        :output-chan (ig/ref :agent/channels)}
   :agent/governance  {:input-chan (ig/ref :agent/channels)}
   :agent/web         {:port 8080}})

;; Integrant Methods
(defmethod ig/init-key :agent/channels [_ {:keys [buffer-size]}]
  (log/info "Initializing channels...")
  {:monitoring-out (async/chan buffer-size)
   :analysis-out   (async/chan buffer-size)
   :optimization-out (async/chan buffer-size)})

(defmethod ig/init-key :agent/monitoring [_ {:keys [output-chan providers poll-interval]}]
  (monitoring/start-monitoring (:monitoring-out output-chan) (map monitoring/->MockProvider providers) poll-interval))

(defmethod ig/init-key :agent/analysis [_ {:keys [input-chan output-chan]}]
  (analysis/start-analysis (:monitoring-out input-chan) (:analysis-out output-chan)))

(defmethod ig/init-key :agent/optimization [_ {:keys [input-chan output-chan]}]
  (optimization/start-optimization (:analysis-out input-chan) (:optimization-out output-chan)))

(defmethod ig/init-key :agent/governance [_ {:keys [input-chan]}]
  (governance/start-governance (:optimization-out input-chan)))

(defmethod ig/init-key :agent/web [_ {:keys [port]}]
  (cloud-agent.web/start-server port))

(defmethod ig/halt-key! :agent/channels [_ chans]
  (log/info "Closing channels...")
  (run! async/close! (vals chans)))

(defmethod ig/halt-key! :agent/web [_ server-stop-fn]
  (log/info "Stopping Web Dashboard...")
  (server-stop-fn))

;; Entry Point
(defn -main [& args]
  (log/info "Starting System...")
  (ig/init config))
