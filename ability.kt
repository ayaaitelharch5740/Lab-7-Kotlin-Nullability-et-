// Step 1 – Définir le modèle Learner et la liste
data class Learner(val name: String, var studentId: Int, var score: Double)

val learners = listOf(
    Learner("John", 223, 140.0),
    Learner("Mark", 548, 120.0),
    Learner("Natalie", 342, 150.0),
    Learner("Sara", 781, 130.0)
)

// Step 2 – Récupérer un étudiant par ID (peut provoquer NPE)
fun getLearnerById(id: Int): Learner {
    return learners.find { it.studentId == id }!!  // crash si non trouvé
}

// Step 3 – Chercher un étudiant par nom (nullable)
fun searchLearnerByName(name: String): Learner? {
    return learners.find { it.name.lowercase() == name.lowercase() }
}

// Step 4 – Lecture des entrées utilisateur
fun main() {
    println("Enter the student's ID:")
    val inputId = readln().toInt()
    println(getLearnerById(inputId))

    println("Enter the student's name:")
    val inputName = readln()
    println(searchLearnerByName(inputName) ?: "Student not found")
}