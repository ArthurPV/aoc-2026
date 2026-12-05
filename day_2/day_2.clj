(require '[clojure.string :as str])

; roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv...

(def day2-pattern ["r" "o" "y" "g" "b" "v"])
(def day2-valid-wps (set day2-pattern))

(defn day2-part1
  []
  (let [content (slurp "./day_2/input.txt")
        wps (str/split content #"")
        pattern day2-pattern
        valid-wps day2-valid-wps
        current-wp (atom "r")
        travel (atom 0)]

    (doseq [wp wps]
      (when (contains? valid-wps wp)
        (let [current-wp-index (.indexOf pattern @current-wp)
              current-requested-wp-index (.indexOf pattern wp)]

          (reset! current-wp wp)

          (cond
            (> current-requested-wp-index current-wp-index)
            (swap! travel + (- current-requested-wp-index current-wp-index))

            (< current-requested-wp-index current-wp-index)
            (swap! travel + (+ current-requested-wp-index (- (count pattern) current-wp-index)))

            :else
            (swap! travel + (count pattern))))))

    (println @travel)))

(defn day2-optimize-input
  []
  (let [content (slurp "./day_2/input.txt")
        wps (str/split content #"")
        wps-map (atom {})
        valid-wps day2-valid-wps
        result (atom "")]
    
    (doseq [wp wps]
      (when (contains? valid-wps wp)
        (let [kw (keyword wp)
              current (get @wps-map kw 0)]
          (swap! wps-map assoc kw (inc current)))))

    (doseq [wp ["r" "v" "b" "g" "y" "o"]]
      (swap! result str (apply str (repeat (get @wps-map (keyword wp) 0) wp))))

     @result))

(defn day2-part2
  []
  (let [content (day2-optimize-input)
        wps (str/split content #"")
        pattern day2-pattern
        valid-wps day2-valid-wps
        current-wp (atom "r")
        travel (atom 0)]

    (doseq [wp wps]
      (when (contains? valid-wps wp)
        (let [current-wp-index (.indexOf pattern @current-wp)
              current-requested-wp-index (.indexOf pattern wp)]

          (reset! current-wp wp)

          (cond
            (> current-requested-wp-index current-wp-index)
            (swap! travel + (- current-requested-wp-index current-wp-index))

            (< current-requested-wp-index current-wp-index)
            (swap! travel + (+ current-requested-wp-index (- (count pattern) current-wp-index)))

            :else
            (swap! travel + (count pattern))))))

    (println @travel)))

(day2-part1)
(day2-part2)
