(ns y2026.day6-spec
  (:require [clojure.pprint :as pp]
            [speclj.core :refer :all]
            [y2026.day6 :as sut]))

(describe "day 6"

  (context "part 1"
    (it "parses"
      (should= {7 #{8}} (sut/parse-line "7-8"))
      (should= {6 #{8 9}} (sut/parse-line "6-9,8"))
      #_(pp/pprint (sut/->graph)))

    #_(it "pr-mesh"
        (sut/pr-mesh (sut/->graph))))

  (it "part 2"
    (should= [33 38] (sut/part-2 (sut/->graph) 2026))))
; 41
