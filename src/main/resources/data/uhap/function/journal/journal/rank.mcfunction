tellraw @s {"text":" "}
tellraw @s {"text":"=== SURVIVOR RANK ===","color":"gold","bold":true}

execute if score @s survivor_rank matches 1 run tellraw @s {"text":"Rank: Novice Survivor","color":"white"}

execute if score @s survivor_rank matches 2 run tellraw @s {"text":"Rank: Survivor","color":"green"}

execute if score @s survivor_rank matches 3 run tellraw @s {"text":"Rank: Adventurer","color":"aqua"}

execute if score @s survivor_rank matches 4 run tellraw @s {"text":"Rank: Veteran","color":"yellow"}

execute if score @s survivor_rank matches 5 run tellraw @s {"text":"Rank: Master Survivor","color":"gold"}

execute if score @s survivor_rank matches 6 run tellraw @s {"text":"Rank: Elite Survivor","color":"light_purple"}

execute if score @s survivor_rank matches 7 run tellraw @s {"text":"Rank: Grandmaster Survivor","color":"red"}

execute if score @s survivor_rank matches 8 run tellraw @s {"text":"Rank: Ultimate Survivor","color":"dark_purple","bold":true}