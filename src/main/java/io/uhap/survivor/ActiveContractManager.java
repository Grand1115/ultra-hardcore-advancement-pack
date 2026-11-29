package io.uhap.survivor;
import io.uhap.survivor.ContractStatus;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class ActiveContractManager
{
    private static final Map<UUID, ContractData>
            ACTIVE_CONTRACTS =
            new HashMap<>();

    public static void setActiveContract(
            UUID playerId,
            Contract contract
    )
    {
        ACTIVE_CONTRACTS.put(
                playerId,
                new ContractData(
                        contract,
                        ContractStatus.ACTIVE
                )
        );
    }

    public static void removeActiveContract(
            UUID playerId
    )
    {
        ACTIVE_CONTRACTS.remove(
                playerId
        );
    }

    public static Contract getActiveContract(
            UUID playerId
    )
    {
        ContractData data =
                ACTIVE_CONTRACTS.get(
                        playerId
                );

        return data == null
                ? null
                : data.contract();
    }

    public static ContractStatus getStatus(
            UUID playerId
    )
    {
        ContractData data =
                ACTIVE_CONTRACTS.get(
                        playerId
                );

        return data == null
                ? null
                : data.status();
    }

    public static void markCompleted(
            UUID playerId
    )
    {
        ContractData data =
                ACTIVE_CONTRACTS.get(
                        playerId
                );

        if (data == null)
        {
            return;
        }

        ACTIVE_CONTRACTS.put(
                playerId,
                new ContractData(
                        data.contract(),
                        ContractStatus.COMPLETED
                )
        );
    }

    private ActiveContractManager()
    {
    }
}