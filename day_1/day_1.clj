(require '[clojure.string :as str])

(defn day1-part1
  []
  (let [content (slurp "./day_1/input.txt")
        ids (str/split-lines content)
        ids-map (atom {})]

    (doseq [id ids]
      (let [kw (keyword id)
            current (get @ids-map kw 0)]
        (swap! ids-map assoc kw (inc current))))

    (let [sorted-ids-map (sort-by val > @ids-map)
          vs (map (fn [i] (parse-long (str (symbol (get (nth sorted-ids-map i) 0))))) '(0 1 2))
          result (* (nth vs 0) (* (nth vs 1) (nth vs 2)))]
      (println result))))

(defn day1-part2
  []
  (let [content (slurp "./day_1/input.txt")
        ids (str/split-lines content)
        ids-map (atom {})]

    (doseq [id ids]
      (let [kw (keyword id)
            current (get @ids-map kw 0)]
        (swap! ids-map assoc kw (inc current))))

    (let [sorted-ids-map (sort-by val @ids-map)
          vs (map (fn [i] (parse-long (str (symbol (get (nth sorted-ids-map i) 0))))) '(0 1 2))
          result (* (nth vs 0) (* (nth vs 1) (nth vs 2)))]
      (println result))))

(day1-part1)
(day1-part2)
