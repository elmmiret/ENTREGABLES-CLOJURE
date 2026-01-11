;Arnau Miret Barull i Daniel Cebrian Segura

(defn evaluar_expressio
  [expr assignacions]
  (let [cmd (first expr)]
    (cond
      (= cmd :val) (second expr)
      (= cmd :var) (get assignacions (second expr))
      (= cmd :add) (+ (evaluar_expressio (second expr) assignacions) (evaluar_expressio (nth expr 2) assignacions))
      (= cmd :sub) (- (evaluar_expressio (second expr) assignacions) (evaluar_expressio (nth expr 2) assignacions))
      (= cmd :mul) (* (evaluar_expressio (second expr) assignacions) (evaluar_expressio (nth expr 2) assignacions))
      (= cmd :div) (let [numerador (evaluar_expressio (second expr) assignacions)
                         denominador (evaluar_expressio (nth expr 2) assignacions)
                         ] 
                     (if (zero? denominador)
                       (do (println "Divisió per zero!") nil)
                       (/ numerador denominador)
                       )
                     )
      )
    )
  )

(defn executar_accio
  [assignacions accio]
  (let [cmd (first accio)]
    (cond
      (= cmd :view) (let [resultat (evaluar_expressio (second accio) assignacions)]
              (when resultat
                (println resultat))
              assignacions)

      (= cmd :ass) (let [variable (second accio)
                 expr-valor (nth accio 2)
                 valor (evaluar_expressio expr-valor assignacions)]
             (if valor
               (assoc assignacions variable valor)
               assignacions)
                     )
      )
    )
  )

(defn interpretar
  [expressio]
  (reduce executar_accio {} expressio))