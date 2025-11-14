//Necesito resolver estos problemas planteados en Scala, soy aprendiz y tengo conocimientos básicos entonces necesito saber identificar, reconocer y aprender el código que vas a generar junto tambien al que yo hice (El código debe ser funcional):
//
//Pregunta 1
//Transforme el siguiente método Java desarrollado de forma imperativa a una versión funcional utilizando Scala.
//
//double myMethod(List<Double> datos) {
//
//    double suma = 0.0;
//    for (int i = 0; i < datos.size(); i++) {
//        suma += datos.get(i);
//    }
//    double promedio = suma / datos.size();
//
//    double sumaCuadrados = 0.0;
//    for (int i = 0; i < datos.size(); i++) {
//        double diferencia = datos.get(i) - promedio;
//        sumaCuadrados += diferencia * diferencia;
//    }
//
//    return Math.sqrt(sumaCuadrados / datos.size());
//}
//
//
//Pregunta 2
//Transformación de calificaciones
//
//En una asignatura universitaria se manejan listas de calificaciones numéricas que, antes de ser registradas oficialmente, deben pasar por un proceso de transformación que puede variar según la política del docente. Algunas veces se requiere redondear cada calificación, otras veces aplicar una bonificación, y en ocasiones disminuir ligeramente aquellas calificadas demasiado altas. Se desea crear una solución en la que exista una función capaz de recibir tanto la lista de calificaciones como la lógica específica de transformación que se quiera aplicar, de manera que dicha función pueda reutilizarse con diferentes políticas. La función deberá producir una nueva lista con las calificaciones ya transformadas según la política que se envíe al momento de usarla.
//
//
//
//Pregunta 3
//Transforme la función anónima a una función con nombre
//
//val generadorSaludoAnonimo: String => (String => String) =
//  (fraseBase: String) =>
//    (nombre: String) =>
//      s"$fraseBase, $nombre!”
//
////Pregunta 1
//
//def myMethod(datos: List[Double]): Double = {
//
//  val promedio = (((datos).sum)/datos.size)
//  ((datos - promedio)*(datos-promedio).sum)/datos.size
//}
//
////Pregunta 2
//def Calificar(calificaciones: List[Double]): Double = {
//
//    def redondear(n:Double ): Double = {
//      Math.round(n)
//    }
//
//    def ayudar(n: Double): Double = {
//      n + 1
//    }
//
//    def notaAlta(n: Double): Double = {
//      if (n > 11) n - 1
//      else n
//    }
//
//    }
//
////Pregunta 3
//
//def SaludoAnonimo(f:String=> String): String ={
//  (fraseBase: String) =>
//    (nombre: String) =>
//      s"$fraseBase, $nombre!”
//}

//Pregunta 1
def myMethod(datos: List[Double]): Double = {
  val promedio = datos.sum / datos.size

  val sumaCuadrados = datos
    .map(d => math.pow(d - promedio, 2))
    .sum

  math.sqrt(sumaCuadrados / datos.size)
}

//Pregunta 2

def transformarNotas(
                      calificaciones: List[Double],
                      politica: Double => Double
                    ): List[Double] = {

  calificaciones.map(politica)
}
//Pregunta 3

def generadorSaludo(fraseBase: String): String => String = {
  (nombre: String) => s"$fraseBase, $nombre!"
}
 //Uso
 val saludoHola = generadorSaludo("Hola")
println(saludoHola("Carlos"))    // Imprime: Hola, Carlos!
