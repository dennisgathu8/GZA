(ns cloud-agent.governance
  (:require [clojure.core.async :as async]
            [clojure.tools.logging :as log]))

(def audit-log (atom []))

(defn authorize-action? [plan]
  ;; Policy: Auto-approve if risk is low
  (= (:risk plan) :low))

(defn log-audit [plan status]
  (let [entry {:timestamp (java.util.Date.)
               :action (:action plan)
               :resource-id (:resource-id plan)
               :status status}]
    (swap! audit-log conj entry)
    (log/info (str "AUDIT: " entry))))

(defn start-governance [input-chan]
  (log/info "Starting Governance Agent...")
  (async/go-loop []
    (when-let [plan (async/<! input-chan)]
      (if (authorize-action? plan)
        (do
          (log-audit plan "APPROVED")
          (log/info "EXECUTING OPTIMIZATION (SIMULATED)"))
        (log-audit plan "REJECTED"))
      (recur))))
