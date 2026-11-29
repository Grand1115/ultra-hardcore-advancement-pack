tellraw @s {"text":" "}
tellraw @s {"text":"=== ULTIMATE SURVIVOR ===","color":"gold","bold":true}

execute if score @s awakening_done matches 1 run tellraw @s {"text":"✅ The Survivor Awakens","color":"green"}
execute unless score @s awakening_done matches 1 run tellraw @s {"text":"☐ The Survivor Awakens","color":"gray"}

execute if entity @s[advancements={uhap:living_legend=true}] run tellraw @s {"text":"✅ Living Legend","color":"green"}
execute unless entity @s[advancements={uhap:living_legend=true}] run tellraw @s {"text":"☐ Living Legend","color":"gray"}

execute if entity @s[advancements={uhap:survivors_legacy=true}] run tellraw @s {"text":"✅ Survivor's Legacy","color":"green"}
execute unless entity @s[advancements={uhap:survivors_legacy=true}] run tellraw @s {"text":"☐ Survivor's Legacy","color":"gray"}

execute if entity @s[advancements={uhap:one_with_the_world=true}] run tellraw @s {"text":"✅ One With The World","color":"green"}
execute unless entity @s[advancements={uhap:one_with_the_world=true}] run tellraw @s {"text":"☐ One With The World","color":"gray"}

execute if entity @s[advancements={uhap:ultimate_survivor=true}] run tellraw @s {"text":"✅ Ultimate Survivor","color":"green"}
execute unless entity @s[advancements={uhap:ultimate_survivor=true}] run tellraw @s {"text":"☐ Ultimate Survivor","color":"gray"}