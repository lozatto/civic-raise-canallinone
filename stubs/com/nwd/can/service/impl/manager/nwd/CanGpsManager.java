package com.nwd.can.service.impl.manager.nwd;
import android.content.Context;
import android.location.Location;
public class CanGpsManager {
    public interface OnGpsStatusChangeListener {
        void onDirectionChanged(byte b);
        void onLocationChanged(Location l);
    }
    public static CanGpsManager getInstance(Context c) { return new CanGpsManager(); }
    public void setDirectionChangedListener(OnGpsStatusChangeListener l) {}
}
