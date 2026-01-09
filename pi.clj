;Daniel Cebrian Segura i Arnau Miret Barrull

(def pi4 (map #(/ %1 %2) (cycle [1.0 -1.0]) (iterate #(+ % 2) 1)))
