//Pregunta 1

def myMethod(datos: List[Double]): Double = {

  val promedio = (((datos).sum)/datos.size)
  ((datos - promedio)*(datos-promedio).sum)/datos.size
}

//Pregunta 2
def Calificar(calificaciones: List[Double]): Double = {

    def redondear(n:Double ): Double = {
      Math.round(n)
    }

    def ayudar(n: Double): Double = {
      n + 1
    }

    def notaAlta(n: Double): Double = {
      if (n > 11) n - 1
      else n
    }

    }

//Pregunta 3

def SaludoAnonimo(f:String=> String): String ={
  (fraseBase: String) =>
    (nombre: String) =>
      s"$fraseBase, $nombre!”
}