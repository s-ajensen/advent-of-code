(ns y2026.day3
  (:require
   [clojure.string :as s]))

(defn- invalid-grid? [lines]
  (reduce (fn [valid? line]
            (or valid? (not= (count (first lines)) (count line))))
    false lines))

(defn grid->trees [grid]
  (let [lines (s/split-lines grid)]
    (when (invalid-grid? lines)
      (throw (ex-info "bad grid" {:grid grid})))
    (->> (for [x (range (count (first lines)))
               y (range (count lines))]
           (if (= \# (get-in lines [y x]))
             [x y]
             nil))
         (filter some?)
         set)))

(defn squares-from [trees [x1 y1 :as tree]]
  (->> (for [[x2 y2 :as tree2] trees
             :when             (not= tree tree2)]
         (let [dx                  (- x2 x1)
               dy                  (- y2 y1)
               [x y :as candidate] [(- x1 dy) (+ y1 dx)]
               corner              [(+ x dx) (+ y dy)]]
           (and (get trees candidate) (get trees corner))))
       (filter seq)
       count))

(defn count-squares [grid]
  (loop [trees (grid->trees grid)
         ct    0]
    (if-let [tree (first trees)]
      (recur (disj trees tree) (+ ct (squares-from trees tree)))
      ct)))
