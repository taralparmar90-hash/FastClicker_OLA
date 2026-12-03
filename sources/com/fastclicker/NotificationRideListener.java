package com.fastclicker;

import android.app.Notification;
import android.os.SystemClock;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.view.accessibility.AccessibilityEvent;
import x.oo0;
import x.va0;
import x.w00;

/* JADX INFO: loaded from: classes.dex */
public class NotificationRideListener extends NotificationListenerService {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification) {
        String packageName;
        if (statusBarNotification == null || (packageName = statusBarNotification.getPackageName()) == null) {
            return;
        }
        if (va0.N(packageName)) {
            packageName = "com.ubercab.driver";
        }
        if (oo0.g0(packageName)) {
            packageName = "com.rapido.rider";
        }
        byte b = -1;
        switch (packageName.hashCode()) {
            case -1724112116:
                if (packageName.equals("com.rapido.rider")) {
                    b = 0;
                }
                break;
            case -1424951015:
                if (packageName.equals("com.ubercab.driver")) {
                    b = 1;
                }
                break;
            case -1396196028:
                if (packageName.equals("com.olacabs.oladriver")) {
                    b = 2;
                }
                break;
            case -321921602:
                if (packageName.equals("com.theporter.android.driverapp")) {
                    b = 3;
                }
                break;
        }
        if (b == 0) {
            Notification notification = statusBarNotification.getNotification();
            RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
            if (rideAutoAcceptService != null && rideAutoAcceptService.N6() && rideAutoAcceptService.z4()) {
                if (notification == null) {
                    rideAutoAcceptService.e4("com.rapido.rider");
                    return;
                }
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(64);
                try {
                    accessibilityEventObtain.setPackageName("com.rapido.rider");
                    accessibilityEventObtain.setEventTime(SystemClock.uptimeMillis());
                    accessibilityEventObtain.setParcelableData(notification);
                    rideAutoAcceptService.w7(accessibilityEventObtain, SystemClock.elapsedRealtimeNanos(), SystemClock.uptimeMillis());
                    return;
                } finally {
                    accessibilityEventObtain.recycle();
                }
            }
            return;
        }
        if (b != 1) {
            if (b == 2) {
                Notification notification2 = statusBarNotification.getNotification();
                RideAutoAcceptService rideAutoAcceptService2 = RideAutoAcceptService.O4;
                if (rideAutoAcceptService2 != null && rideAutoAcceptService2.N6() && rideAutoAcceptService2.x4()) {
                    if (notification2 == null) {
                        rideAutoAcceptService2.e4("com.olacabs.oladriver");
                        return;
                    }
                    AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(64);
                    try {
                        accessibilityEventObtain2.setPackageName("com.olacabs.oladriver");
                        accessibilityEventObtain2.setEventTime(SystemClock.uptimeMillis());
                        accessibilityEventObtain2.setParcelableData(notification2);
                        rideAutoAcceptService2.onAccessibilityEvent(accessibilityEventObtain2);
                        return;
                    } finally {
                        accessibilityEventObtain2.recycle();
                    }
                }
                return;
            }
            if (b != 3) {
                return;
            }
        }
        RideAutoAcceptService rideAutoAcceptService3 = RideAutoAcceptService.O4;
        if (rideAutoAcceptService3 != null) {
            rideAutoAcceptService3.e4(packageName);
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification statusBarNotification) {
        w00 w00Var;
        if (statusBarNotification == null || statusBarNotification.getPackageName() == null || !"com.olacabs.oladriver".equals(statusBarNotification.getPackageName())) {
            return;
        }
        statusBarNotification.getNotification();
        RideAutoAcceptService rideAutoAcceptService = RideAutoAcceptService.O4;
        if (rideAutoAcceptService == null || (w00Var = rideAutoAcceptService.O0) == null || w00Var.d == null) {
            return;
        }
        w00Var.c("Filter matched, but the ride notification disappeared before Accept was available.", w00Var.f);
    }
}
