(ns y2026.day1-spec
  (:require [speclj.core :refer :all]
            [y2026.day1 :as sut]))

(def sample [57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76])

(describe "day 1"

  (context "part 1"

    (it "finds most common 1"
      (let [result (sut/most-common sample 1)]
        (should-contain 57 result)
        (should= 1 (count result))))

    (it "finds most common 3"
      (should= #{76 57 43} (set (sut/most-common sample 3))))

    (it "is solved"
      (should= 239018234 (sut/part-1))))

  (context "part 2"

    (it "finds least common 1"
      (let [result (sut/least-common sample 1)]
        (should-contain 55 result)
        (should= 1 (count result))))

    (it "finds least common 3"
      (should= #{55 45 78} (set (sut/least-common sample 3))))

    (it "is solved"
      (should= 136246968 (sut/part-2)))))
