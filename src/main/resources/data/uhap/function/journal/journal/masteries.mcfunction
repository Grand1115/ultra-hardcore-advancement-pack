tellraw @s {"text":" "}
tellraw @s {"text":"=== MASTERIES ===","color":"gold","bold":true}

execute if score @s warrior_mastery matches 1 run tellraw @s {"text":"✅ Warrior","color":"green"}
execute unless score @s warrior_mastery matches 1 run tellraw @s {"text":"☐ Warrior","color":"gray"}

execute if score @s miner_mastery matches 1 run tellraw @s {"text":"✅ Miner","color":"green"}
execute unless score @s miner_mastery matches 1 run tellraw @s {"text":"☐ Miner","color":"gray"}

execute if score @s farmer_mastery matches 1 run tellraw @s {"text":"✅ Farmer","color":"green"}
execute unless score @s farmer_mastery matches 1 run tellraw @s {"text":"☐ Farmer","color":"gray"}

execute if score @s explorer_mastery matches 1 run tellraw @s {"text":"✅ Explorer","color":"green"}
execute unless score @s explorer_mastery matches 1 run tellraw @s {"text":"☐ Explorer","color":"gray"}

execute if score @s trader_mastery matches 1 run tellraw @s {"text":"✅ Trader","color":"green"}
execute unless score @s trader_mastery matches 1 run tellraw @s {"text":"☐ Trader","color":"gray"}
