package android.ext.settings.app;

import android.annotation.Hide;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.GosPackageState;
import android.content.pm.GosPackageStateFlag;

@Hide
public class AswBlockFrontCamera extends AppSwitch {
    public static final AswBlockFrontCamera I = new AswBlockFrontCamera();

    private AswBlockFrontCamera() {
        gosPsFlag = GosPackageStateFlag.BLOCK_FRONT_CAMERA;
    }

    @Override
    protected boolean getDefaultValueInner(Context ctx, int userId, ApplicationInfo appInfo,
            GosPackageState ps, StateInfo si) {
        return false;
    }

    public boolean get(GosPackageState ps) {
        return getNonDefaultValue(ps);
    }
}
