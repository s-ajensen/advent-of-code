(ns y2026.day4-spec
  (:require [speclj.core :refer :all]
            [y2026.day4 :as sut]))

(describe "day 4"

  (context "part 1"

    (it "produces?"
      (should (sut/produces? "??b?????" "b"))
      (should (sut/produces? "??bg?v??" "bvbg"))
      (should (sut/produces? "o??v???y" "ovyvo"))
      (should (sut/produces? "rgbrgbrgbr" "rgb")))

    (it "instructions"
      (should= 1 (sut/min-instructions "?"))
      (should= 1 (sut/min-instructions "???"))
      (should= 1 (sut/min-instructions "??b?????"))
      (should= 4 (sut/min-instructions "??bg?v??")))

    #_(it "solves"
        (should= 7990 (sut/part-1))))

  (context "part 2"
    (it "solves"
      (should= 1729 (sut/part-2)))))
