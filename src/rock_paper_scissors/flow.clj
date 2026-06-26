;; flow holds all logic related to flow control implements
;; monands that can be used for handling failure states without
;; the use of try/catch
(ns rock-paper-scissors.flow)

(defn success [val]
  {:status :success, :value val})

(defn failure "Outlines a failure state" [err]
  {:status :failure, :error err})
