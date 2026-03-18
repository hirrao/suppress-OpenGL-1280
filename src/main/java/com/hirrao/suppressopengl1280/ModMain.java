package com.hirrao.suppressopengl1280;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;

@Mod(
    modid = ModMain.MODID,
    version = Tags.VERSION,
    name = "Suppress OpenGL Errors",
    acceptedMinecraftVersions = "[1.7.10]")
public class ModMain {

    public static final String MODID = "suppressopengl1280";
    public static final Logger LOG = LogManager.getLogger(MODID);

    @SidedProxy(
        clientSide = "com.hirrao.suppressopengl1280.ClientProxy",
        serverSide = "com.hirrao.suppressopengl1280.CommonProxy")
    public static CommonProxy proxy;
}
