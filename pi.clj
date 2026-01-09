<<<<<<< HEAD
(def pi4
  (map #(/ %1 %2) (cycle [1.0 -1.0]) (iterate #(+ % 2) 1)))

(defn pi [e]
  (loop [terms pi4
         acc 0]
    (let [t1 (first terms)
          t2 (second terms)]
      (if (< (Math/abs (- t1 t2)) e)
        (* 4.0 (+ acc t1)) ;sumem t1 aquí pq no ha entrat al recur i ens falta un valor a acc
        (recur (rest terms) (+ acc t1))))))
=======
;Daniel Cebrian Segura i Arnau Miret Barrull

(def pi4 (map #(/ %1 %2) (cycle [1.0 -1.0]) (iterate #(+ % 2) 1)))
>>>>>>> 4b0f02830a0bb093a7869a024e73db40134f528a
