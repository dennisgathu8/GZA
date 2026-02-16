(ns cloud-agent.web
  (:require [org.httpkit.server :as http]
            [compojure.core :refer [defroutes GET]]
            [compojure.route :as route]
            [hiccup.page :refer [html5]]
            [cloud-agent.governance :as governance]
            [cheshire.core :as json]
            [clojure.tools.logging :as log]))

(defn dashboard []
  (html5
    [:head
     [:title "Cloud Cost Agent Dashboard"]
     [:meta {:http-equiv "refresh" :content "2"}] ;; Auto-refresh every 2s
     [:style "body { font-family: sans-serif; padding: 20px; }
              table { border-collapse: collapse; width: 100%; }
              th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
              th { background-color: #f2f2f2; }
              .APPROVED { color: green; }
              .REJECTED { color: red; }"]]
    [:body
     [:h1 "Autonomous Cloud Cost Optimization Agent"]
     [:h2 "Live Audit Log"]
     [:table
      [:thead
       [:tr [:th "Timestamp"] [:th "Resource ID"] [:th "Action"] [:th "Status"]]]
      [:tbody
       (for [entry (reverse @governance/audit-log)]
         [:tr
          [:td (str (:timestamp entry))]
          [:td (:resource-id entry)]
          [:td (str (:action entry))]
          [:td {:class (:status entry)} (:status entry)]])]]]))

(defroutes app-routes
  (GET "/" [] (dashboard))
  (GET "/api/status" [] {:status 200 :headers {"Content-Type" "application/json"} :body (json/generate-string @governance/audit-log)})
  (route/not-found "Not Found"))

(defn start-server [port]
  (log/info (str "Starting Web Dashboard on port " port "..."))
  (http/run-server app-routes {:port port}))
