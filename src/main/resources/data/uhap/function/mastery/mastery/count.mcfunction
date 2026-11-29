scoreboard players set @s uhap_mastery_count 0

execute unless entity @s[advancements={uhap:master_warrior=true}] run scoreboard players set @s warrior_mastery 0
execute if entity @s[advancements={uhap:master_warrior=true}] run scoreboard players set @s warrior_mastery 1

execute unless entity @s[advancements={uhap:master_miner=true}] run scoreboard players set @s miner_mastery 0
execute if entity @s[advancements={uhap:master_miner=true}] run scoreboard players set @s miner_mastery 1

execute unless entity @s[advancements={uhap:master_farmer=true}] run scoreboard players set @s farmer_mastery 0
execute if entity @s[advancements={uhap:master_farmer=true}] run scoreboard players set @s farmer_mastery 1

execute unless entity @s[advancements={uhap:master_explorer=true}] run scoreboard players set @s explorer_mastery 0
execute if entity @s[advancements={uhap:master_explorer=true}] run scoreboard players set @s explorer_mastery 1

execute unless entity @s[advancements={uhap:master_trader=true}] run scoreboard players set @s trader_mastery 0
execute if entity @s[advancements={uhap:master_trader=true}] run scoreboard players set @s trader_mastery 1

execute if score @s warrior_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1
execute if score @s miner_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1
execute if score @s farmer_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1
execute if score @s explorer_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1
execute if score @s trader_mastery matches 1 run scoreboard players add @s uhap_mastery_count 1