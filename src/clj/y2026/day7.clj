(ns y2026.day7
  (:require
   [clojure.string :as str]))

(defn ->inspect [x]
  ;(spit "foob.txt" (pr-str x))
  (prn x)
  x)

(defn ->long [s]
  (parse-long s))

(defn- parse-pos [subject [_is _at coords]]
  (let [coords (str/split coords #",")]
    {:kind :position :subject (keyword subject) :val (mapv ->long coords)}))

(defn- parse-between [subject [_is _between p1 _and p2]]
  (let [locations (->> [p1 p2] (map keyword) set)]
    {:kind :between :subject (keyword subject) :deps locations}))

(defn- parse-offset [subject [_is offset _between target]]
  (let [offset (str/split offset #",")]
    {:kind    :offset
     :subject (keyword subject)
     :deps    #{(keyword target)}
     :val     (mapv ->long offset)}))

(defn parse [line]
  (let [[subject & rest] (str/split line #" ")]
    (case (second rest)
      "at"     (parse-pos subject rest)
      "between" (parse-between subject rest)
      (parse-offset subject rest))))

(declare evaluate)

(defn- offset [nodes node]
  (assoc node :val
    (let [delta  (:val node)
          target (nodes (first (:deps node)))]
      (mapv + delta (:val (evaluate nodes target))))))

(defn- between [nodes node]
  (assoc node :val
    (let [targets         (map nodes (:deps node))
          [coord1 coord2] (map (comp :val #(evaluate nodes %)) targets)
          delta           (mapv #(/ (- %1 %2) 2) coord2 coord1)]
      (mapv + coord1 delta))))

(defn evaluate [nodes node]
  (prn node)
  (case (:kind node)
    :position node
    :offset   (offset nodes node)
    :between  (between nodes node)))

(defn find [nodes]
  (let [nodes (zipmap (map :subject nodes) nodes)]
    (:val (evaluate nodes (:SHOVEL nodes)))))

(defn part-2 [nodes]
  (let [nodes (zipmap (map :subject nodes) nodes)]
    (:val (evaluate nodes (:DFVGMW nodes)))))
