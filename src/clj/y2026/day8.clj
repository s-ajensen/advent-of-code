(ns y2026.day8
  (:require
   [clojure.string :as str]))

(defn ->inspect [x]
  (prn "->inspect " x)
  x)

(defn ->password [{:keys [seed start len]}]
  (loop [pwd seed
         n   1]
    (if (>= (count pwd) (+ start len))
      (subs pwd (dec start) (dec (+ start len)))
      (recur
        (str pwd (str/reverse (subs pwd (dec n) (dec (* 2 n)))))
        (inc n)))))
