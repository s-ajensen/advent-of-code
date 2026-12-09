(ns y2026.day8-spec
  (:require [speclj.core :refer :all]
            [y2026.day8 :as sut]))

(describe "day 8"

  (context "part 1"
    (it "find example"
      (should= "dceacbed"
        (sut/->password
         {:seed  "abcde"
          :start 60
          :len   8})))

    (it "solves"
      (should= ""
        (sut/->password
         {:seed  "gsvckrtf"
          :start 1476
          :len   16})))))
