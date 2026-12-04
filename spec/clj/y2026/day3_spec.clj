(ns y2026.day3-spec
  (:require [speclj.core :refer :all]
            [y2026.day3 :as sut]))

(describe "day 3"

  (context "part 1"

;  #.###
;; .##.#
;; ##.##
;; .#.#.
;; .##.#"

    (it "detects squares"
      (should= 1 (sut/count-squares "##\n##\n"))
      (should= 1 (sut/count-squares "#...#\n.....\n.....\n.....\n#...#"))
      ;(should= 1 (sut/count-squares "#.###\n.##.#\n##.##\n.#.#.\n.##.#"))

      (should= 2 (sut/count-squares "#..#\n.##.\n.##.\n#..#"))
      (should= 2 (sut/count-squares "#...#\n.....\n..#.#\n.....\n#.#.#"))

      ;(should= 5 (sut/count-squares "#.#.#\n.....\n#.#.#\n.....\n#.#.#"))
      )

    (it "is solved"
      (should= 1794 (sut/count-squares (slurp "resources/y2026/day3.dat"))))))
