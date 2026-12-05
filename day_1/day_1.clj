(require '[clojure.string :as str])

(defn day1-part1
  []
  (def content (slurp "./day_1/input.txt"))
  (def ids (str/split-lines content))
  (def ids-map (atom {}))
  (doseq [id ids]
    (def kw (keyword id))
    (def current (get @ids-map kw 0))
    (swap! ids-map assoc kw (inc current)))
  (def sorted-ids-map (sort-by val > @ids-map))
  (def vs (map (fn [i] (parse-long (str (symbol (get (nth sorted-ids-map i) 0))))) '(0 1 2)))
  (def result (* (nth vs 0) (* (nth vs 1) (nth vs 2))))
  (println result))

(defn day1-part2
  []
  (def content (slurp "./day_1/input.txt"))
  (def ids (str/split-lines content))
  (def ids-map (atom {}))
  (doseq [id ids]
    (def kw (keyword id))
    (def current (get @ids-map kw 0))
    (swap! ids-map assoc kw (inc current)))
  (def sorted-ids-map (sort-by val @ids-map))
  (def vs (map (fn [i] (parse-long (str (symbol (get (nth sorted-ids-map i) 0))))) '(0 1 2)))
  (def result (* (nth vs 0) (* (nth vs 1) (nth vs 2))))
  (println result))

(day1-part1)
(day1-part2)
