(ns rock-paper-scissors.core
  (:gen-class)
  (:require [rock-paper-scissors.flow :as flow]))

;; keys / value pair of what beats what
(def rule {:rock :scissors,  :paper :rock,  :scissors :paper})

(defn rand-choice "Get a random choice from the choices map returns a key'd symbol" []
  (rand-nth (keys rule)))

(defn read-choice "Prompt user for choice" []
  (print "rock|paper|scissors? ")
  (flush)
  (let [c (read-line) k (keyword c)]
    (if (contains? rule k)
      (flow/success k)
      (flow/failure (str "can't compute value " + c)))))

(defn compute-winner [playerc cpuc]
  ;; short circut a draw
  (if (= playerc cpuc)
    {:gamestate :draw}
    ;; otherwise continue to play the game
    ;; get the respective value and see if the player won
    ;; deduction can be used where if the the cond isn't true the player lost
    (if (= (get rule playerc) cpuc)
      {:gamestate :player-won}
      {:gamestate :player-lost})))

(defn play "play the game, return a status outcome" [playerc cpuc]

  (case (:gamestate (compute-winner playerc cpuc))
    :draw (println "It was a draw! ")
    :player-won (println "You win!!")
    :player-lost (println "you lost :'(")))

(defn handle-choice-fail [err]
  (println (str err))
  (System/exit 1))

(defn -main
  []
  (let [result (read-choice)]
    (case (:status result)
      :success (play (:value result) (rand-choice))
      :failure (handle-choice-fail (:error result)))))
