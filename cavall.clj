;Daniel Cebrián Segura i Arnau Miret Barrull

(defn dins [[x y]]
  (and (< x 9) (< y 9) (>= x 1) (>= y 1)))

(defn moviments [[x y]]
  (let [moviments_possibles [[2 1] [2 -1] [-2 1] [-2 -1]
                             [1 2] [1 -2] [-1 2] [-1 -2]]]
    (filter dins 
            (map (fn [[dx dy]] [(+ x dx) (+ y dy)]) 
                 moviments_possibles))))

(defn pot-anar3 [origen, desti]
  (let [possibles_ubicacions (comp 
                           (mapcat moviments)
                           (mapcat moviments)
                           (mapcat moviments)
                           (filter (fn [[x y]] (= [x y] desti)))
                           ),
    camins (into [] possibles_ubicacions [origen])]
       (not (empty? camins))))

