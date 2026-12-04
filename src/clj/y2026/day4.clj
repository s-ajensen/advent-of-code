(ns y2026.day4
  (:require
   [clojure.string :as str]))

(def codes (str/split-lines (slurp "resources/y2026/day4.dat")))

(def alphabet "roygbv")
(defn language []
  (->> [""]
       (iterate (fn [n] (for [m n c alphabet] (str m c))))
       (apply concat)
       rest))

(defn produces? [code expr]
  (let [pattern (str/replace code "?" (format "[%s]" alphabet))
        expr    (->> (cycle expr) (take (count code)) (apply str))]
    (re-matches (re-pattern pattern) expr)))

(defn min-instructions [code]
  (let [lang (language)]
    (count (first (drop-while #(not (produces? code %)) lang)))))

(defn part-1 []
  (reduce + (pmap min-instructions codes)))

(defn valid? [code p]
  (->> (map-indexed vector code)
       (remove (comp #{\?} second))
       (group-by #(mod (first %) p))
       vals
       (every? #(apply = (map second %)))))

(defn part-2 []
  (let [code (apply concat codes)]
    (first (filter (partial valid? code) (iterate inc 1)))))
