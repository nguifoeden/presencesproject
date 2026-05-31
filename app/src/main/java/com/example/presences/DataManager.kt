package com.example.presences

import com.example.presences.models.Course
import com.example.presences.models.CourseStat
import com.example.presences.models.ScheduleEvent
import com.example.presences.models.Student

object DataManager {
    val students = mutableListOf(
        Student("1", "Jean Paul", "jean.paul@email.com", 2),
        Student("2", "Marie Claire", "marie.claire@email.com", 0),
        Student("3", "Paul Bernard", "paul.bernard@email.com", 5),
        Student("4", "Alice Martin", "alice.martin@email.com", 1),
        Student("5", "Lucas Petit", "lucas.petit@email.com", 3),
        Student("6", "Julie Moret", "julie@email.com", 0),
        Student("7", "Pierre Durand", "pierre@email.com", 4),
        Student("8", "Sophie Legrand", "sophie@email.com", 2),
        Student("9", "Marc Simon", "marc@email.com", 1),
        Student("10", "Chloé Leroy", "chloe@email.com", 0),
        Student("11", "Thomas Dubois", "thomas@email.com", 3),
        Student("12", "Emma Roux", "emma@email.com", 0),
        Student("13", "Hugo Lemaire", "hugo@email.com", 2),
        Student("14", "Léa Bertrand", "lea@email.com", 1),
        Student("15", "Nathan Fournier", "nathan@email.com", 5),
        Student("16", "Manon Girard", "manon@email.com", 0),
        Student("17", "Louis Bonnet", "louis@email.com", 2),
        Student("18", "Jade Muller", "jade@email.com", 1),
        Student("19", "Arthur Vincent", "arthur@email.com", 0),
        Student("20", "Zoe Lefebvre", "zoe@email.com", 3)
    )

    val courses = listOf(
        Course("1", "Développement Android", "A204", "08:00 - 10:00", "25/05/2024"),
        Course("2", "Base de données", "B102", "10:30 - 12:30", "25/05/2024"),
        Course("3", "Réseaux Informatiques", "C301", "14:00 - 16:00", "26/05/2024"),
        Course("4", "Algorithmique", "A201", "08:00 - 10:00", "27/05/2024"),
        Course("5", "Sécurité Web", "B205", "11:00 - 13:00", "28/05/2024"),
        Course("6", "Intelligence Artificielle", "D402", "15:00 - 17:00", "29/05/2024")
    )

    val courseStats = listOf(
        CourseStat("1", "Développement Android", "25/05/2024", "08:00 - 10:00", listOf(students[0], students[2], students[6])),
        CourseStat("2", "Base de données", "25/05/2024", "10:30 - 12:30", emptyList()),
        CourseStat("3", "Réseaux Informatiques", "26/05/2024", "14:00 - 16:00", listOf(students[2], students[4], students[7], students[10], students[14])),
        CourseStat("4", "Algorithmique", "27/05/2024", "08:00 - 10:00", listOf(students[0], students[12])),
        CourseStat("5", "Sécurité Web", "28/05/2024", "11:00 - 13:00", listOf(students[3])),
        CourseStat("6", "Intelligence Artificielle", "29/05/2024", "15:00 - 17:00", listOf(students[2], students[14], students[19], students[10]))
    )

    val weeklySchedule = listOf(
        ScheduleEvent("Lundi", "Développement Android", "08:00 - 10:00", "A204", "Paul Smith"),
        ScheduleEvent("Lundi", "Base de données", "10:30 - 12:30", "B102", "Marie Durand"),
        ScheduleEvent("Mardi", "Réseaux Informatiques", "14:00 - 16:00", "C301", "Jean Petit"),
        ScheduleEvent("Mercredi", "Algorithmique", "08:00 - 10:00", "A201", "Alice Lemaire"),
        ScheduleEvent("Jeudi", "Sécurité Web", "11:00 - 13:00", "B205", "Hugo Vincent"),
        ScheduleEvent("Vendredi", "Intelligence Artificielle", "15:00 - 17:00", "D402", "Marc Leroy")
    )
}
