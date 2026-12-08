(ns y2026.day5
  (:require
   [clojure.math.combinatorics :as combo]
   [clojure.string :as str]))
(defn ->inspect [x]
  (prn "->inspect " x)
  x)
(defn- ->long [s]
  (parse-long s))

(defn- ->lit [content]
  (fn
    ([] (->long content))
    ([n] (->long (str n content)))))
(defn- ->mult [content]
  (fn [n] (* n (->long (subs content 1)))))
(defn- ->div [content]
  (fn [n] (quot n (->long (subs content 1)))))
(defn- ->oct [_content]
  (fn [n] (->long (Long/toString n 8))))
(defn- ->bksp [_content]
  (fn [n] (quot n 10)))
(defn- ->replace [content]
  (let [[a b] (str/split content #"->")]
    (fn [n] (->long (str/replace (str n) a b)))))

(defn parse [s]
  (let [content (apply str (drop 1 (drop-last s)))]
    (cond
      (= "ident" content)            identity
      (->long content)               (->lit content)
      (str/starts-with? content "*") (->mult content)
      (str/starts-with? content "/") (->div content)
      (= "oct" content)              (->oct content)
      (= "bksp" content)             (->bksp content)
      :else                          (->replace content))))

(defn search
  ([cmd-strs ct] (search cmd-strs ct 0))
  ([cmd-strs ct initial]
   (->> (map parse cmd-strs)
        (cons identity)
        (#(combo/selections % ct))
        distinct
        (map #(drop-while (fn [f] (= initial (f initial))) %))
        (map #(reduce (fn [val f] (f val)) initial %))
        set)))

;; (let [cmds (cons identity (map parse cmd-strs))
;;         cmds (distinct (combo/selections cmds ct))]
;;     (set (map #(reduce (fn [val f] (f val)) initial %) cmds)))

(defn part-2 [cmd-strs]
  (->> (loop [seen #{0}]
         (let [more (into seen
                      (comp (mapcat #(search cmd-strs 1 %))
                        (filter #(< % 10000)))
                      seen)]
           (if (= more seen) seen (recur more))))
       (reduce +)))
