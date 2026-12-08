(ns y2026.day6
  (:require
   [clojure.math :as math]
   [clojure.pprint :as pp]
   [clojure.set :as set]
   [clojure.string :as str]))

(defn ->inspect [x]
  (prn "->inspect " x)
  x)

(defn- ->long [s]
  (parse-long s))

(def input (slurp "resources/y2026/day6.dat"))

(defn- insert [m key val]
  (update m (->long key) (fnil conj #{}) (->long val)))

(defn parse-line [line]
  (let [[root children] (str/split line #"-")
        children        (str/split children #",")]
    (reduce #(insert %1 root %2) {} children)))

(defn ->graph []
  (let [g (->> input
               str/split-lines
               (map parse-line)
               (reduce merge))]
    (apply merge-with set/union g (for [[a bs] g, b bs] {b #{a}}))))

(defn conns [graph node]
  (count (graph node)))
(defn corner? [graph node]
  (= 2 (conns graph node)))

(defn- top-row [graph]
  (let [start (first (filter #(corner? graph %) (keys graph)))]
    (loop [row [start] seen #{start}]
      (let [cur (peek row)]
        (if (and (next row) (corner? graph cur))
          row
          (let [connections (graph cur)
                next        (->> connections
                                 (filter #(and (<= (conns graph %) 3) (not (seen %))))
                                 first)]
            (recur (conj row next) (conj seen next))))))))

(defn- rows [graph]
  (let [top (top-row graph)]
    (loop [rows [top] placed (set top)]
      (let [below (mapv (fn [n] (first (remove placed (graph n)))) (peek rows))]
        (if (some nil? below)
          rows
          (recur (conj rows below) (into placed below)))))))

(defn pr-mesh [graph]
  (spit "resources/y2026/out.dat" (str/join "\n" (rows graph))))

(defn- coords [rows]
  (into {} (for [[y row]  (map-indexed vector rows)
                 [x node] (map-indexed vector row)]
             [node [x y]])))

(defn- rotation [[ax ay] [bx by]]
  (let [n (+ (* ax ax) (* ay ay))
        c (/ (+ (* ax bx) (* ay by)) n)
        s (/ (- (* ax by) (* ay bx)) n)]
    (fn [[x y]]
      [(- (* x c) (* y s)) (+ (* x s) (* y c))])))

(defn- reflection [[bx by]]
  (let [n (+ (* bx bx) (* by by))]
    (fn [[x y]]
      (let [k (/ (* 2 (+ (* x bx) (* y by))) n)]
        [(- (* k bx) x) (- (* k by) y)]))))

(defn part-2 [graph node]
  (let [pts     (coords (rows graph))
        targets {1 [47 30] 2 [29 59] 3 [56 35]}
        axis    (mapv - (targets 2) (targets 1))
        rotate  (rotation (mapv - (pts 2) (pts 1)) axis)
        local   (fn [pt] (rotate (mapv - pt (pts 1))))
        flip    (if (= (local (pts 3)) (mapv - (targets 3) (targets 1)))
                  identity
                  (reflection axis))
        move    (fn [pt] (mapv + (targets 1) (flip (local pt))))]
    (move (pts node))))
