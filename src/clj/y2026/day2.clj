(ns y2026.day2
  (:require [clojure.string :as str]))

(defn parse [s]
  (map (zipmap "roygbv" (range)) (str/trim s)))

(defn dist [from to]
  (inc (mod (- to from 1) 6)))

(defn part1 [input]
  (let [xs (parse input)]
    (reduce + (map dist (cons 0 xs) xs))))

(defn part2 [input]
  (loop [pos   0
         left  (frequencies (parse input))
         total 0]
    (if (empty? left)
      total
      (let [nxt (->> (iterate #(mod (dec %) 6) pos)
                     (filter left)
                     first)]
        (recur nxt
          (dissoc left nxt)
          (+ total (dist pos nxt) (* 6 (dec (left nxt)))))))))
