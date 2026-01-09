;; 1 - Daniel Cebrian Segura
;; 2 - Arnau Miret Barrull

(ns knn)

;; --------------------- FUNCIONS DE SUPORT -----------------------

(defn absolut "calcula el valor absolut" [x]
  (if (< x 0) (- x) x))

(defn quadrat "eleva al quadrat" [x] 
  (* x x))

(defn minim_de_la_coleccio ;; implementació pròpia de la funció min-key 
  "a partir d'una funció (f) i una col·lecció (col),
  retorna l'element x de col per al qual f(x) es el mínim"
  [f col]
  (if (empty? col)
    nil ;; retorna nil si la col·lecció es buida
    ;; en cas contrari, recorrem la col·lecció buscant l'x per al qual f(x) és mínim
    ;; 'f' aplica la funció de distància entre conjunt de 'col' pertinent i el conjunt 'test'
    (reduce (fn [millor-fins-ara actual]
              (let [millor-valor (f millor-fins-ara)
                    actual-valor (f actual)]
                (if (< actual-valor millor-valor)
                  actual
                  millor-fins-ara
                  )))
            col)))

;; --------------------- DEFINIR 3 FUNCIONS PER CALCULAR DISTÀNCIES ----------------------------

(defn de "calcula la distància euclidea de dos seqüències" [v w]
  (Math/sqrt 
   (reduce + 
           (map (fn [vi wi] (quadrat (- vi wi))) v w))))

(defn dm "calcula la distància manhattan entre dos seqüències" [v w]
  (reduce + 
          (map (fn [vi wi] (absolut (- vi wi))) v w)))

(defn dh "calcula la distància hamming normalitzada entre dos seqüències" [v w]
  (/ (reduce + 
             (map (fn [vi wi] (if (not= vi wi) 1 0)) v w))
     (count v)))

;; -------------------- FUNCIÓ PER IMPLEMENTAR KNN --------------------------

(defn knn "funció knn" [f conj-dades] ;; ex: [dh mushroom]
  (fn [test] ;; ex: tst-mushroom
    ;; troba l'element de 'conj-dades' que té la distància mínima a 'test'
    ;;    farem servir una funció auxiliar 'minim_de_la_coleccio' que ens retornarà el 
    ;;    'vei-mes-proper' (), el qual és el valor mínim d'aplicar 'f' (f(v,w)) (funció distància) a
    ;;    a tots els conjunts de dades 'item-conj-dades' de 'conj-dades' (v) i el mateix 'test' (w)
    (let [vei-mes-proper (minim_de_la_coleccio (fn [item-conj-dades]
                                      (f (:x item-conj-dades) test))
                                    conj-dades)]
      ;; agafem 'y' (), que es el que volem
      (:y vei-mes-proper))))