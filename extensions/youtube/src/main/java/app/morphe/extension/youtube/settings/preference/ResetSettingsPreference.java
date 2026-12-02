package app.morphe.extension.youtube.settings.preference;

import static app.morphe.extension.shared.StringRef.str;

import android.app.AlertDialog;
import android.content.Context;
import android.preference.Preference;
import android.util.AttributeSet;

import app.morphe.extension.shared.Utils;
import app.morphe.extension.shared.settings.Setting;

/**
 * Puts every setting back to the default this build ships with, then restarts the app.
 *
 * <p>The defaults are the ones in the code, so a reset also restores the choices this build
 * makes differently from stock Morphe.
 */
@SuppressWarnings({"unused", "deprecation"})
public class ResetSettingsPreference extends Preference {

    {
        setOnPreferenceClickListener(pref -> {
            Context context = getContext();
            new AlertDialog.Builder(context)
                    .setTitle(str("morphe_reset_settings_title"))
                    .setMessage(str("morphe_reset_settings_message"))
                    .setNegativeButton(android.R.string.cancel, null)
                    .setPositiveButton(str("morphe_settings_reset"), (dialog, which) -> {
                        Setting.preferences.clear();
                        Utils.restartApp(context);
                    })
                    .show();
            return true;
        });
    }

    public ResetSettingsPreference(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    public ResetSettingsPreference(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public ResetSettingsPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public ResetSettingsPreference(Context context) {
        super(context);
    }
}
