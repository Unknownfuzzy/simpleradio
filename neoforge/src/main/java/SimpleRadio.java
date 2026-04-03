package com.codinglitch.simpleradio;

import net.neoforged.fml.common.Mod;

@Mod("simpleradio")
public class SimpleRadio {

    static {
        System.out.println(">>> STATIC INIT FIRED <<<");
    }

    public SimpleRadio() {
        System.out.println(">>> SIMPLE RADIO CONSTRUCTOR FIRED <<<");
        throw new RuntimeException("MOD LOADED SUCCESSFULLY");
    }
}