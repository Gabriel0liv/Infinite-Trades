# Infinite Trades

A lightweight server-side mod that allows specific players to have unlimited trades with villagers and wandering traders in Minecraft 1.20.1.

## Overview

Infinite Trades provides a simple tag-based system that grants players the ability to trade infinitely with villagers and wandering traders. This is particularly useful for server administrators who want to reward specific players, create special shops, or facilitate testing and creative building without trade limitations.

The mod works entirely server-side and requires no client installation, making it perfect for multiplayer servers and modpacks where you need to control trading mechanics without affecting all players.

## How It Works

When a player with the configured tag (default: `infinite_trades`) interacts with a villager or wandering trader, the mod automatically resets all trade uses before the trading GUI opens. This allows the player to trade the same offers repeatedly without waiting for restocks.

## Features

- **Tag-Based System**: Players with a configurable tag can trade infinitely
- **Server-Side Only**: No client installation required
- **Lightweight**: Minimal performance impact using efficient Forge events

- **Debug Mode**: Optional per-player debug messages for testing
- **Universal Compatibility**: Works with all villager types and wandering traders
- **Secure**: Only operators can configure the system

No client-side installation is required. The mod works entirely on the server.

## Configuration

The mod creates a configuration file at `config/infinitetrades-server.toml` with the following options:

```toml
[General Settings]
    # Enable or disable the infinite trading system
    enabled = true
    
    # The player tag that allows for infinite trading with villagers
    playerTag = "infinite_trades"
    
    # Enable debug messages for infinite trade interactions
    debugMode = false
```

## Commands

All commands require operator permission (level 2).

### Toggle System
```
/infinitetrades toggle <true|false>
```
Enables or disables the infinite trades system.

### Set Player Tag
```
/infinitetrades tag <tagName>
```
Changes the required player tag. Players with this tag will have infinite trades.

### Toggle Debug Mode
```
/infinitetrades debug <true|false>
```
Enables or disables debug messages for the player who executes the command. When enabled, you will receive messages when trade uses are reset.

### Check Status
```
/infinitetrades status
```
Displays the current configuration (enabled status, player tag, debug mode).

## Usage

### Granting Infinite Trades to a Player

To give a player infinite trades, add the configured tag to them:

```
/tag <player> add infinite_trades
```

### Removing Infinite Trades from a Player

To remove infinite trades from a player:

```
/tag <player> remove infinite_trades
```

### Changing the Tag

If you want to use a different tag (e.g., `vip_trader`):

```
/infinitetrades tag vip_trader
```

Then grant it to players:

```
/tag <player> add vip_trader
```

### Server Events
- **Trading Competitions**: Run events where players can trade freely
- **Quest Rewards**: Grant temporary infinite trades as quest completion rewards
- **Minigames**: Create trading-based games without stock limitations

## Compatibility

- **Minecraft Version**: 1.20.1
- **Mod Loader**: Forge 47.4.10+
- **Side**: Server-side (client installation optional but not required)


## Why This Mod?

While some servers use plugins or datapacks for infinite trades, these solutions often:
- Require complex command blocks or functions
- Don't work with modded villagers
- Have compatibility issues with other mods
- Require client-side installation
- Affect all players instead of specific ones

Infinite Trades provides a clean, server-side solution that works universally with any merchant entity, any mod, and requires zero client-side setup while maintaining granular control over who gets the benefits.

## Credits

**Author**: SatDPhoe
