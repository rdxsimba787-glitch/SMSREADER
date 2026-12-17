package com.ishan.sms;

import java.io.IOException;

public class HttpError extends IOException {
    public final int code;
    public HttpError(int code) { super("HTTP " + code); this.code = code; }
}
