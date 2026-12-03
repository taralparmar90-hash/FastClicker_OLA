package com.fastclicker.link.core;

import x.th0;

/* JADX INFO: loaded from: classes.dex */
public final class LinkWire {
    public static final String DAEMON_CLASS = "com.fastclicker.link.daemon.LinkDaemon";
    public static final String EXIT_LOG = "/data/local/tmp/fc_link.exits";
    public static final int F_DESTROY = 6;
    public static final int F_ERROR = 4;
    public static final int F_EXIT = 3;
    public static final int F_STDERR = 2;
    public static final int F_STDIN = 0;
    public static final int F_STDIN_CLOSE = 5;
    public static final int F_STDOUT = 1;
    public static final int IN_PING = 13;
    public static final int IN_SWIPE = 12;
    public static final int IN_TAP = 10;
    public static final int IN_TAP_DIRECT = 11;
    private static final String[] KEEP_ALLOWED = {"SYSTEM_ALERT_WINDOW", "SCHEDULE_EXACT_ALARM", "REQUEST_INSTALL_PACKAGES", "GET_USAGE_STATS", "USE_FULL_SCREEN_INTENT", "POST_NOTIFICATION", "RUN_IN_BACKGROUND", "RUN_ANY_IN_BACKGROUND", "START_FOREGROUND", "WAKE_LOCK", "ACCESS_ACCESSIBILITY", "BACKGROUND_START_ACTIVITY", "AUTO_START", "BOOT_COMPLETED", "SYSTEM_EXEMPT_FROM_HIBERNATION"};
    private static final String[] KEEP_IGNORED = {"AUTO_REVOKE_PERMISSIONS_IF_UNUSED"};
    public static final int KIND_CONTROL = 0;
    public static final int KIND_EXEC = 1;
    public static final int KIND_INPUT = 2;
    public static final String LOG_FILE = "/data/local/tmp/fc_link.log";
    public static final int MAGIC = 1179405105;
    public static final String NICE_NAME = "fastclicker_link";
    public static final int OP_PING = 1;
    public static final int OP_QUIT = 2;
    public static final String SUPERVISOR_TAG = "fc_link_supervisor";

    private LinkWire() {
    }

    public static String directLaunch(String str, String str2, int i, String str3, String str4, int i2) {
        return th0.j(new StringBuilder("(setsid "), serverCommand(str, str2, i, str3, str4, i2), " >/data/local/tmp/fc_link.log 2>&1 </dev/null &)");
    }

    private static void keep(StringBuilder sb, String str, String str2, String str3) {
        th0.o(sb, "case \"$o\" in *\"", str2, ": ", str3);
        th0.o(sb, "\"*) : ;; ", "*\"", str2, ": default\"*) cmd appops set ");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        th0.o(sb, str3, " >/dev/null 2>&1 ;; ", "*\"", str2);
        sb.append(": \"*) cmd appops set ");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        sb.append(str3);
        sb.append(" >/dev/null 2>&1; f=\"$f ");
        sb.append(str2);
        sb.append("\" ;; ");
        sb.append("*) cmd appops set ");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(' ');
        sb.append(str3);
        sb.append(" >/dev/null 2>&1 ;; esac; ");
    }

    public static String permissionKeeper(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("o=$(cmd appops get ");
        sb.append(str);
        sb.append(" 2>/dev/null); f=\"\"; ");
        for (String str2 : KEEP_ALLOWED) {
            keep(sb, str, str2, "allow");
        }
        for (String str3 : KEEP_IGNORED) {
            keep(sb, str, str3, "ignore");
        }
        th0.o(sb, "pm grant ", str, " android.permission.POST_NOTIFICATIONS", " >/dev/null 2>&1; ");
        th0.o(sb, "pm grant ", str, " android.permission.WRITE_SECURE_SETTINGS", " >/dev/null 2>&1; ");
        th0.o(sb, "cmd deviceidle whitelist 2>/dev/null | grep -q \"user,", str, ",\" || { cmd deviceidle whitelist +", str);
        sb.append(" >/dev/null 2>&1; ".replace("; ", ";"));
        sb.append(" f=\"$f BATTERY\"; }; ");
        sb.append("[ -n \"$f\" ] && echo \"PERM_FIXED$f\"; ");
        return sb.toString();
    }

    public static String serverCommand(String str, String str2, int i, String str3, String str4, int i2) {
        return "app_process -Djava.class.path=" + str + " /system/bin --nice-name=fastclicker_link com.fastclicker.link.daemon.LinkDaemon " + str2 + " " + i + " " + str3 + " " + str4 + " " + i2;
    }

    public static String supervisorLaunch(String str, String str2, int i, String str3, String str4, int i2) {
        return th0.j(new StringBuilder("(setsid nohup sh -c '"), supervisorScript(str, str2, i, str3, str4, i2), "' fc_link_supervisor >/dev/null 2>&1 </dev/null &)");
    }

    public static String supervisorScript(String str, String str2, int i, String str3, String str4, int i2) {
        return "trap \"\" HUP TERM INT; while [ -f " + str + " ]; do if [ -z \"$(pidof fastclicker_link)\" ]; then t=$(date +%s); " + serverCommand(str, str2, i, str3, str4, i2) + " >/data/local/tmp/fc_link.log 2>&1 </dev/null; rc=$?; d=$(( $(date +%s) - t )); [ $(stat -c %s /data/local/tmp/fc_link.exits 2>/dev/null || echo 0) -gt 32768 ] && rm -f /data/local/tmp/fc_link.exits; echo \"$(date +%m-%d_%H:%M:%S) server ended rc=$rc after ${d}s\" >> /data/local/tmp/fc_link.exits; [ $rc -eq 0 ] && exit 0; [ $d -lt 5 ] && sleep 20; fi; sleep 2; done";
    }
}
