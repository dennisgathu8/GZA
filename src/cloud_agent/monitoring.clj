(ns cloud-agent.monitoring
  (:require [clojure.core.async :as async]
            [clojure.tools.logging :as log]))

;; Protocol for Cloud Providers
(defprotocol CloudProvider
  (fetch-usage [this] "Fetches current resource usage metrics."))

;; Mock Implementation for Simulation
(defrecord MockProvider [provider-name]
  CloudProvider
  (fetch-usage [_]
    (log/info (str "Fetching usage from " provider-name "..."))
    ;; Simulate fetching data with some random variance
    (let [cpu-util (rand-int 100)
          mem-util (rand-int 100)]
      [{:id (str (java.util.UUID/randomUUID))
        :provider provider-name
        :type :ec2-instance
        :cpu-utilization cpu-util
        :memory-utilization mem-util
        :cost-per-hour (rand 2.0)}])))

(defn start-monitoring [output-chan providers poll-interval-ms]
  (log/info "Starting Continuous Monitoring Agent...")
  (async/go-loop []
    (doseq [provider providers]
      (let [usage-data (fetch-usage provider)]
        (doseq [resource usage-data]
          (async/>! output-chan resource))))
    (async/<! (async/timeout poll-interval-ms))
    (recur)))
