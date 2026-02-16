(ns cloud-agent.optimization
  (:require [clojure.core.async :as async]
            [clojure.tools.logging :as log]))

(defn generate-optimization-plan [analyzed-resource]
  (let [savings (* (:cost-per-hour analyzed-resource) 24 30 0.5)] ;; Rough est. 50% savings
    {:resource-id (:id analyzed-resource)
     :action (:recommendation analyzed-resource)
     :estimated-savings savings
     :risk :low}))

(defn start-optimization [input-chan output-chan]
  (log/info "Starting Optimization Agent...")
  (async/go-loop []
    (when-let [analyzed (async/<! input-chan)]
      (let [plan (generate-optimization-plan analyzed)]
        (log/info (str "Generated plan: " (:action plan) " for " (:resource-id plan)))
        (async/>! output-chan plan))
      (recur))))
