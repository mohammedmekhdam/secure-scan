package egypt.mod.secure_scan.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.google.gson.Gson;

import egypt.mod.secure_scan.domain.model.Visitor;

public class SharedPreferencesUtilImpl implements SharedPreferencesUtil {
    public final String PREFS_NAME = "Scan_prefs";
    private final String KEY_DEFAULT_LOCATION = "defaultLocation";
    private final String kEY_OPERATOR_ID = "operator_Id";
    private final String KEY_VISITOR = "visitor";
    private final SharedPreferences prefs;
    private final Gson gson;


    public SharedPreferencesUtilImpl(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void setOperatorId(long operatorId) {
        prefs.edit().putLong(kEY_OPERATOR_ID, operatorId).apply();

        Log.i("JOO", "def operator = " + getOperatorId());
    }

    public long getOperatorId() {
        return prefs.getLong(kEY_OPERATOR_ID, -1);
    }

    public void setDefaultLocation(long locationId) {
        prefs.edit().putLong(KEY_DEFAULT_LOCATION, locationId).apply();
        Log.i("JOO", "def location = " + getDefaultLocation());
    }

    public long getDefaultLocation() {
        return prefs.getLong(KEY_DEFAULT_LOCATION, 0);
    }

    @Override
    public Visitor getVisitorData() {
        String json = prefs.getString(KEY_VISITOR, null);
        if (json != null) {
            return gson.fromJson(json, Visitor.class);
        }
        return null;
    }

    @Override
    public void setVisitorData(Visitor visitor) {
        String json = gson.toJson(visitor);
        prefs.edit().putString(KEY_VISITOR, json).apply();
    }

}
