(ns y2026.day5-spec
  (:require [clojure.string :as str]
            [speclj.core :refer :all]
            [y2026.day5 :as sut]))

(describe "day 5"

  (context "part 1"

    (context "commands"

      (it "lit"
        (should= 3 ((sut/parse "[3]")))
        (should= 9 ((sut/parse "[9]")))
        (should= 99 ((sut/parse "[9]") 9)))

      (it "mult"
        (should= 0 ((sut/parse "[*3]") 0))
        (should= 9 ((sut/parse "[*3]") 3)))

      (it "div"
        (should= 3 ((sut/parse "[/3]") 9))
        (should= 2 ((sut/parse "[/7]") 17)))

      (it "oct"
        (should= 11 ((sut/parse "[oct]") 9)))

      (it "bksp"
        (should= 0 ((sut/parse "[bksp]") 2))
        (should= 2 ((sut/parse "[bksp]") 21)))

      (it "A->B"
        (should= 313 ((sut/parse "[5->3]") 515))))

    (context "search"

      (it "lits"
        (should= #{0 1 2} (sut/search ["[1]" "[2]"] 1))
        (should= #{0 1 2 21 22 12 11} (sut/search ["[1]" "[2]"] 2))
        (should= #{0 1 2} (sut/search ["[1]" "[2]" "[2]"] 1)))

      (it "lits & *"
        (should= #{1 0} (sut/search ["[1]" "[*2]"] 1))
        (should= #{0 1 2 11} (sut/search ["[1]" "[*2]"] 2))))

    (it "is solved"
      (let [vals (-> (slurp "resources/y2026/day5.dat")
                     str/trim
                     (str/split #" ")
                     (sut/search 3))]
        (should= 17676 (reduce + (filter some? vals))))))

  (context "part 2"
    (it "is solved"
      (let [cmds (-> (slurp "resources/y2026/day5.dat")
                     str/trim
                     (str/split #" "))]
        (should= 40180768 (sut/part-2 cmds))))))
