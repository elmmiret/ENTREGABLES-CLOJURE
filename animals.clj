;; Arnau Miret Barrull i Daniel Cebrian Segura

(ns animals
  (:require [clojure.string :as str])
  )

(defn Animal "Classe pare animal" []
  (fn [missatge]
    (cond
      (= missatge "parlar") "grr"
      :else nil)))

(defn Gat "Classe filla d'animal Gat" []
  (let [pare (Animal)]
    (fn [missatge]
      (cond
        (= missatge "parlar") "méu"
        :else (pare missatge)))))

(defn Tigre "Classe filla d'animal Tigre" []
  (let [pare (Animal)]
    (fn [missatge]
      (pare missatge))))

(defn parlarN "Funció que fa parlar a l'animal requerit N vegades" [anim n]
  (let [adir (anim "parlar")]
    (str/join " " (repeat n adir))))

(def animal (Animal))
(def gat (Gat))
(def tigre (Tigre))
