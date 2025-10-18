<div align="center">

# MultiYggdrasil

[![GitHub Release](https://img.shields.io/github/release/QiuShui1012/MultiYggdrasil.svg)](https://github.com/QiuShui1012/MultiYggdrasil/releases/)
[![Github License](https://img.shields.io/github/license/QiuShui1012/MultiYggdrasil)](https://github.com/QiuShui1012/MultiYggdrasil/blob/neoforge/LICENSE.txt)
[![QQ Group](https://img.shields.io/badge/QQ%20group-108917413-yellow)](https://qm.qq.com/q/XJGuYx9W6u)

[简体中文](README.ch.md) | **Chinese**

</div>

## Summary

MultiYggdrasil is a ~~Forge | Fabric |~~ NeoForge server-side only mod,
this means running on client will not provide any function.  
It allows the server to set multiple Yggdrasil API sources, including the official and other external authentication servers.  
Config design is inspired by [MultiLogin](https://github.com/CaaMoe/MultiLogin),
Some codes are borrowed from [authlib-injector](https://github.com/yushijinhun/authlib-injector/) under the AGPL-3.0 license.  

## Ely.by Authentication Support

This mod now supports [Ely.by](https://ely.by/) authentication service, which provides an alternative to Mojang's authentication system.  
**Important**: To use Ely.by authentication, clients must have [authlib-injector](https://github.com/yushijinhun/authlib-injector/) installed in their launcher.

For detailed information about Ely.by authentication setup and usage, please refer to:
- [Ely.by Documentation](https://docs.ely.by/en/minecraft-auth.html)
- [Ely.by Website](https://ely.by/)

~~patchwork~~

## Deploy

Java requirement follows Minecraft versions, no need to install `authlib-injector` for server-side, no pre mods, and no need to add or modify `JVM` arguments.

**Note**: If you plan to use Ely.by authentication, clients must have `authlib-injector` installed in their launcher. See the [Ely.by Documentation](https://docs.ely.by/en/minecraft-auth.html) for detailed setup instructions.

Same as the most part of other mods, there are only three steps:
1. [Download](https://github.com/QiuShui1012/MultiYggdrasil/releases/latest) mod
2. Throw it into mods
3. Launch the server

## Configuration

A template:
```toml
# This config is located at config/multi-yggdrasil.toml
[SomeRandomMirror]                       # The name, can be set freely, has no impacts.
type = "OFFICIAL"                        # The type, now has 3 types, "OFFICIAL", "BLESSING_SKIN", and "ELY_BY".
authHost = "https://a.random.mirror"     # (1.20.2-) The specific value of "OFFICIAL" type. The tail of URL *should not* has '/'.
accountsHost = "https://a.random.mirror" # (1.20.3-) The specific value of "OFFICIAL" type. The tail of URL *should not* has '/'.
sessionHost = "https://a.random.mirror"  # The specific value of "OFFICIAL" type. The tail of URL *should not* has '/'.
ordinal = 0                              # The ordinal, decided the order of use for this source

[MojangOfficialAPI]
type = "OFFICIAL"                        # When using "OFFICIAL" type, there can be no sessionHost property,
ordinal = 1                              # and it will use the official API.

[ElyBy]
type = "ELY_BY"                          # Ely.by authentication service
apiRoot = "https://authserver.ely.by"   # Ely.by API root URL (without trailing slash)
ordinal = 2

[LittleSkin]
type = "BLESSING_SKIN"                   # ↙ The specific value of "BLESSING_SKIN" type. The tail of URL *should* has '/'.
apiRoot = "https://littleskin.cn/api/yggdrasil/"
ordinal = 3
```

## Version Supporting
1.19.1-: Accept supporting requests. If there are no requests, we will not do any tests, fix bugs, or porting.  
1.19.1+: LTS.  