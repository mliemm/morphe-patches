package app.morphe.extension.youtube.settings.preference;

import android.content.Context;
import android.preference.Preference;
import android.util.AttributeSet;

import app.morphe.extension.youtube.patches.SiteUpdate;

/**
 * Asks patch.mliem.com for a newer build of this app right now, instead of waiting for the daily check.
 */
@SuppressWarnings({"unused", "deprecation"})
public class CheckForUpdatePreference extends Preference {

    {
        setOnPreferenceClickListener(pref -> {
            SiteUpdate.checkNow(getContext());
            return true;
        });
    }

    public CheckForUpdatePreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }
    public CheckForUpdatePreference(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
    public CheckForUpdatePreference(Context context, AttributeSet attrs) {
        super(context, attrs);
    }
    public CheckForUpdatePreference(Context context) {
        super(context);
    }
}
