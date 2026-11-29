package seg2505.lab10;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Test instrumenté (Espresso) : il tourne sur un émulateur ou un appareil.
 * Il vérifie que la barre de navigation du bas affiche bien chaque fragment.
 */
@RunWith(AndroidJUnit4.class)
public class MainActivityNavigationTest {

    @Rule
    public ActivityScenarioRule<MainActivity> rule = new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void accueilAfficheAuDemarrage() {
        onView(withId(R.id.text_home))
                .check(matches(withText("Bienvenue au laboratoire 10 : CI/CD avec CircleCI")));
    }

    @Test
    public void clicSurTableauDeBordAfficheLeFragment() {
        onView(withId(R.id.navigation_dashboard)).perform(click());
        onView(withId(R.id.text_dashboard)).check(matches(isDisplayed()));
    }

    @Test
    public void clicSurNotificationsAfficheLeFragment() {
        onView(withId(R.id.navigation_notifications)).perform(click());
        onView(withId(R.id.text_notifications)).check(matches(isDisplayed()));
    }
}
