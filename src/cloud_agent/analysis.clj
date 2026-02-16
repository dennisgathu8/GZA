(ns cloud-agent.analysis
  (:require [clojure.core.async :as async]
            [clojure.tools.logging :as log]))

(defn analyze-resource [resource]
  (cond
    (< (:cpu-utilization resource) 5)
    (assoc resource :analysis :idle :recommendation :terminate)

    (< (:memory-utilization resource) 20)
    (assoc resource :analysis :over-provisioned :recommendation :rightsize-down)

    :else
    (assoc resource :analysis :optimal :recommendation :none)))

(defn start-analysis [input-chan output-chan]
  (log/info "Starting Pattern Recognition Agent...")
  (async/go-loop []
    (when-let [resource (async/<! input-chan)]
      (let [analyzed (analyze-resource resource)]
        (when (not= (:analysis analyzed) :optimal)
          (log/info (str "Detected issue: " (:analysis analyzed) " for " (:id analyzed)))
          (async/>! output-chan analyzed)))
      (recur))))
