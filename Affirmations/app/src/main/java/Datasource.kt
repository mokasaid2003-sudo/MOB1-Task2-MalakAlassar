package com.AffirmationsApp

class Datasource {

    fun loadAffirmations(): List<Affirmation> {
        return listOf(
            Affirmation(R.string.affirmation1, R.drawable.ic_launcher_foreground),
            Affirmation(R.string.affirmation2, R.drawable.ic_launcher_foreground),
            Affirmation(R.string.affirmation3, R.drawable.ic_launcher_foreground),
            Affirmation(R.string.affirmation4, R.drawable.ic_launcher_foreground),
            Affirmation(R.string.affirmation5, R.drawable.ic_launcher_foreground),
            Affirmation(R.string.affirmation6, R.drawable.ic_launcher_foreground)
        )
    }
}
