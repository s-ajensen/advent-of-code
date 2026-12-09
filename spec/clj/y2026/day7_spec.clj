(ns y2026.day7-spec
  (:require [clojure.string :as str]
            [speclj.core :refer :all]
            [y2026.day7 :as sut]))

(describe "day 7"

  #_(context "part 1"

      (it "parses lines"
        (should= {:kind    :position
                  :subject :A
                  :val     [10606 13707]}
          (sut/parse "A is at 10606,13707"))

        (should= {:kind    :between
                  :subject :SHOVEL
                  :deps    #{:F :C}}
          (sut/parse "SHOVEL is between F and C"))

        (should= {:kind    :offset
                  :subject :B
                  :deps    #{:A}
                  :val     [17 -161]}
          (sut/parse "B is +17,-161 from A")))

      (it "converges on shovel"
        (let [input ["A is at 10606,13707"
                     "B is +17,-161 from A"
                     "C is -91,+60 from D"
                     "E is at 10379,13888"
                     "G is +0,-0 from H"
                     "SHOVEL is between F and C"
                     "F is at 9960,13817"
                     "D is between E and B"]]
          (should= [10185 13797]
            (sut/find (map sut/parse input)))))

      #_(it "is solved"
          (should= [13254 10308]
            (->> (slurp "resources/y2026/day7.dat")
                 str/split-lines
                 (map sut/parse)
                 sut/find)))

      #_(it "doesn't contain duplicates"
          (let [input (slurp "resources/y2026/day7.dat")
                nodes (map sut/parse (str/split-lines input))]
            (should= (count nodes) (count (zipmap (map :subject nodes) nodes))))))

  (focus-context "part2"
    (it "foo"
      (->> (slurp "resources/y2026/day7.dat")
           str/split-lines
           sut/parse-all)
      (->> (slurp "resources/y2026/day7.dat")
           str/split-lines
           sut/parse-all
           sut/part-2))))
