package org.example;

/**
 * GameType adında bir enum (sabitlerin bir koleksiyonu) tanımlar. Bu enum, oyunun hangi türde oynanacağını belirtmek için kullanılır.
 * GameType enum'unda aşağıdaki üç sabit bulunur:
 * PLAYER_VS_PLAYER: Bu sabit, oyuncu vs oyuncu modunu temsil eder. Yani, iki oyuncunun karşılıklı olarak oynadığı bir oyundur.
 * PLAYER_VS_BOT: Bu sabit, oyuncu vs bot modunu temsil eder. Yani, bir oyuncunun bir botla karşı karşıya oynadığı bir oyundur.
 * BOT_VS_BOT: Bu sabit, bot vs bot modunu temsil eder. Yani, iki botun karşılıklı olarak oynadığı bir oyundur.
 */
public enum GameType {
    PLAYER_VS_PLAYER,
    PLAYER_VS_BOT,
    BOT_VS_BOT
}
