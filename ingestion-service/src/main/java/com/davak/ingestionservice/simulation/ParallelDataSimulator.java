package com.davak.ingestionservice.simulation;

import com.davak.ingestionservice.dto.EnergyUsageDto;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

@Component
@Slf4j
public class ParallelDataSimulator implements CommandLineRunner {

    private final RestClient restClient;
    private final Random random = new Random();

    @Value("${simulation.parallel-threads}")
    private int parallelThreads;

    @Value("${simulation.requests-per-interval}")
    private int requestsPerInterval;

    @Value("${simulation.endpoint}")
    private String ingestionEndpoint;

    private final ExecutorService executorService;

    public static final String[] deviceIds = {
            "2a5a6a02-8f2d-4696-aaf7-76c7658b370b",
            "84a3dc4d-cf14-4900-ace1-38af266c3746",
            "3b98d87e-7599-4acb-9bda-188ab16d3902",
            "a690a936-7f21-4fe4-9212-74894b23403f",
            "85c3ce2d-fab9-438d-8582-b3d14f2a400c",
            "f465f8e0-d27d-4b80-acc8-a3a50577f3e3",
            "a6a29e62-6fb8-44d1-88f6-d9b130e95b5f",
            "985517f2-68b1-43c2-b98a-8c208e4fa4fa",
            "e4cd9ae2-ea60-47ee-9fe0-de0f46edbc96",
            "d08e2265-abc5-4df4-97b0-c4e68bb4f3d4",
            "0a0efb86-38bf-49cc-afef-89de6c9f0170",
            "18876a3a-0737-4037-a3be-d130ae6d216d",
            "7f0887d3-da7a-40c5-ab73-ccdcdc6b24a9",
            "9965dd91-30ea-4438-8ae7-becdbbc3f06c",
            "7af5b9bf-bde9-485c-ba66-f1053e838fce",
            "4cd1fb03-414b-4753-977c-380ab7aec7bf",
            "5908eec3-6228-4c96-a30f-cf352e5f165d",
            "40c75c75-e15b-4835-8b18-e7e5c2feaa0f",
            "a22a0d9c-be3a-4d42-9594-0254d9a44b00",
            "d6aa0a6e-cda1-4ce7-b4e8-1b98b08e6d38",
            "3563a666-1f83-4c1f-b1d6-6da5eb8c0577",
            "2be6b07d-c824-4c62-918a-b84b0d7e470a",
            "7fea5be1-bc85-41da-bb7d-a31ec1014d04",
            "a3222eff-5d70-4f71-8123-2d7144c1398a",
            "29bd2c57-116a-4450-b556-732b2fc5ce29",
            "85e9b817-b1a3-410b-8e81-3c975ff2b2c4",
            "d1d32adf-0cbd-41a1-b7f2-6ff0b33919d6",
            "7dbf6031-6813-457f-adf1-03ff1a1b2e63",
            "821eb52f-cff2-4610-b7ec-3474b798cec5",
            "cd168226-6cfb-489c-8746-25303aff988f",
            "e2264125-374a-4c09-a21d-edfb8642c99a",
            "48099a3a-5dca-4891-971d-974c703a9ad7",
            "dc37ec51-3f19-4163-9b5c-8c7df4436d4b",
            "b3cdaa62-67e0-4e11-8626-9fe23054d13e",
            "bc39ef79-0a9e-4e5f-87b9-9f0705e96f1e",
            "5967789d-7247-4bde-9909-2f33ba0b83f2",
            "af6ec7a6-6907-4ae1-8ef8-99c7ccbe4719",
            "fb5d10a7-5949-47a2-bd75-229caa26944c",
            "4c053018-42ae-43be-a3f1-85d57b82f8f7",
            "c30945e8-f723-4066-b487-941c97e8b85d",
            "c4043437-0ca0-4aa6-9b4d-161ed9f5bdd8",
            "9dad8a86-cb42-460a-b537-8b8a6209cc2f",
            "99989e1a-0108-48c4-8dac-909be38b5c06",
            "6838f39b-14c4-4861-9264-599e42e7a03b",
            "cfad82de-c60e-45ed-a665-5197eecac228",
            "a2b279eb-e8ce-4cbf-9699-18027a6a4aa9",
            "949dec59-5ec9-417c-bf09-18a2fb69b3a1",
            "2677f5e4-068a-40b4-b506-5b88fc02c26f",
            "ac0778e8-e7a2-4bab-a049-a7f65d7e6588",
            "1db807d5-6459-4a0e-ac71-ddc35bd405fa",
            "c672678b-447c-4243-a326-87e7b86f1366",
            "9fc57214-6836-49a0-a969-97d5589c1536",
            "a2b3ba16-a1fc-4f89-b43b-eefa1d5ab20a",
            "fcadd8d9-b661-45ea-9774-4b13a0b8851f",
            "514b9e26-5e9b-4c30-b7c1-57d7de6afb58",
            "3ec91270-47f3-48c2-b789-babbeb253306",
            "0f516a7c-0e8b-42d6-acb0-f6534e278d96",
            "56b44bdf-d73f-4d93-a607-b2d42009f4bd",
            "a12305ad-240e-4e3b-a268-2dc348a4fc63",
            "9b7bde57-59f6-4af4-b840-ea8ff45cb7a2",
            "abea982c-df58-4d18-b9e9-b31b95a26a4b",
            "3785bc8f-1c5f-4c7c-96d4-4635cf80d8a8",
            "08a90b2b-11f1-4ed5-aff9-be6dfe27c0fc",
            "164060d5-3638-4310-ba6a-3b7c845d51b7",
            "f5c22ac8-0478-4f6a-885d-1e0fe71d1b77",
            "63979adb-d10e-436a-be07-d088841eb083",
            "daeff766-e73f-4318-b386-15e31f558cff",
            "ab7b9425-8742-40ec-b23d-1a0f4ea6d090",
            "ddfec889-141e-41b0-9e7a-1cf3fb3e84a2",
            "62face13-4647-4739-9466-5fa1ff8a7d97",
            "95344a8c-598a-4efe-8f1b-4561d550abe4",
            "07405421-b84e-4490-86a9-72e5b8825130",
            "70683787-4531-4a8a-9fc7-a87bfcd1a1ff",
            "a1a35117-efdc-4406-bcaf-ddd7e87809d5",
            "6007e9ef-ec9f-4d35-9efd-acd9ae0b030c",
            "585fee33-496f-4f49-8b8e-ca21f8ac71dc",
            "bffc70ed-c0fc-4f12-93da-a616796969a7",
            "a6ba6912-0a12-4e12-a560-a3017e3b524e",
            "0c3c6ddf-98ac-410c-8a94-3b66d3b37e49",
            "ec78fedb-01cd-4b02-a2b2-ec7acfbc8151",
            "57c64587-d882-47e8-8ef1-5b59aea591c8",
            "bac705eb-7d9c-4cbb-80e7-ea72f67fd866",
            "e32a8c18-7bc2-4ab8-aa21-b68dd851cb8d",
            "3491e26a-fb36-4512-8e97-9819b096c473",
            "04edea22-979d-4b6b-8bc9-84baf6d4a813",
            "61b3b40c-f20e-42e6-8c90-943f8fa49382",
            "3a741721-2840-4246-a865-f2528aa2350c",
            "965b640a-70f2-46f6-9dd3-051e372f6728",
            "7cb6ed05-7e0a-4049-814f-6e795bea3e4a",
            "9859751a-5032-4b0e-9419-b3f725710604",
            "53631b11-c27c-46c1-8f7e-7c6de858e11d",
            "9db1d462-aae3-4106-b002-d0de6e874cc3",
            "d5d2d4c0-fac5-4463-abc2-c54fb0aa1614",
            "aa6ce399-8962-4b24-aec5-5d73e056b834",
            "d9c71662-67f5-44a1-be10-04ee5b2f77e7",
            "68772906-4b21-4ead-b99c-1281038db129",
            "4290defc-4fa8-4b81-9bb5-381f2de0f661",
            "ddf4a1b9-3734-45aa-90b5-316a8e7da4d0",
            "1d5f0ce0-1eaf-4285-ab98-8deaec5342d7",
            "dad498a1-90be-4074-9567-8918d48604ba",
            "3dd201a5-0adc-4619-962c-21c192a43db0",
            "cd435f0a-3e15-4192-9c1c-8be17db427b6",
            "6a4f1da1-8ac0-4d86-9260-cb5550e22198",
            "08311b28-0c41-44b9-a5be-99012d25a53b",
            "af5c438d-b4ed-4915-9656-c7ec707f175b",
            "516e1408-8d0f-48f8-b311-9fe3d0d0250c",
            "35ac4b8c-7337-42af-a4bb-e20b805640cb",
            "a230613b-a5a1-4f5a-884a-92ca5e32e9e5",
            "7a8df379-1cc2-4c2b-8d26-3fedd2feaa5b",
            "cbd04b45-0a80-4bd9-81fc-67eeec38b6fd",
            "27ba3b8a-0b26-4e5b-b9d5-8e3cdbde2150",
            "51196362-8ac5-4206-a43b-b9abfd2ca0c5",
            "ebed4233-24fd-4e75-bf32-ae0655118380",
            "2d5d58ac-fa7f-4549-af2f-39a284ab2497",
            "77e5b6d0-45ec-4503-9804-26e9863da3a9",
            "3db335bb-ea43-4d92-8ad5-af8b5e63788e",
            "6eb226cc-024d-4048-abd1-7017b306d06c",
            "8fb3feca-1119-42af-b5f1-c68a65b54acb",
            "bfac0055-1fb0-456a-915c-c1496eee2155",
            "ebe72f99-7352-4ed8-907d-bcb9c29e5863",
            "67113157-a55c-4c09-9e37-66807725a08a",
            "126cb1e5-1717-460f-a112-f48ad342a870",
            "ea325629-82af-4b70-8996-f40b4c398a0a",
            "dcece04a-853b-46bd-87ce-a4d3d267995d",
            "347065ad-e239-4386-b8c7-48153544c667",
            "6733f13c-0182-475f-bc07-b7675f4b158a",
            "2822341e-583c-42cc-b080-0079cd2efbd8",
            "5e09d572-4120-47e4-9185-d71db96ae44e",
            "8d690b28-398a-4fb5-97ea-a0fa3380c660",
            "921088a0-9603-400b-bb76-b7a7cc0ca95b",
            "8166bdf0-7d88-428d-b1e6-15145fd77a76",
            "4ae68742-b9b6-42cd-93c2-e812b7b0d3de",
            "7d166a55-a8dc-412f-9afd-767b70016565",
            "da3dbebe-c76c-455f-8d83-7c1be5cbbb38",
            "099306b8-cb21-4baf-bba6-5a305eb4d6e4",
            "10560b0d-8c30-4994-b5a0-fe2545f364b4",
            "f3fa463a-658e-40d9-bb6b-4fdb177b0eaf",
            "57f33d82-3761-47a1-874b-0cfb4c33bfe8",
            "7fac9b94-f5ed-4cb1-bb5e-65df4f5d34d1",
            "b98a91ed-cece-4c3d-9b17-82cd4b2dc56d",
            "a45d2013-971d-45fa-8197-235b56d7d59f",
            "5b963df4-4552-427a-8774-07f182a86e18",
            "18c93cc8-73ff-4b1d-bce5-32798c90186e",
            "45bec9ee-bb54-4832-910c-f37ad046dc8d",
            "2fc46361-3789-40ce-a7e1-4c8d6fc43634",
            "6d81f928-d3a7-42f1-b443-41c8d392593e",
            "ad190b19-c7bc-40fc-aa94-732d9b7b083c",
            "0153306a-d1d2-4d38-a552-4a140784551b",
            "e1a50184-ac84-4e9e-889a-b1fc857cd1ff",
            "879258a1-59c5-4264-b69c-ef6ea5e621a8",
            "d216425b-3084-408a-9811-b5624bfbddec",
            "46b90c29-1924-41c2-a0db-fcff550c35ae",
            "85c46b60-688d-4441-b9e4-aa203454fe75",
            "bc52caae-b218-47f6-87b0-b675543f7f50",
            "009d4594-988c-450b-ab81-4a490264f558",
            "fa92aaa0-eab4-442b-b1f0-21fa9ef433ad",
            "fdf7b996-1a67-4089-80cc-0919d9feb38b",
            "55358c5a-ba74-4dfe-a2ff-da9d4e7089d2",
            "02f78403-5271-4a2b-ac53-ee76f83891e3",
            "1b08d440-5cf2-425c-8591-c9dc572432d8",
            "695cd03e-a072-482a-8938-a7bc1618eb3c",
            "f5e4b443-e1ca-433f-81ca-64d5130ec2a4",
            "aed49015-80a0-4cbf-a3a8-6ebc01467538",
            "fb01f660-929b-41c7-ae92-a0daecc596cc",
            "85963986-a7f0-40b0-8f45-283a452cf700",
            "28e8aaf4-7da2-436b-9dbe-951b8c04a745",
            "3bea6040-17e2-4781-8bf2-838d7f9aeab8",
            "74c77eb3-180f-4d44-ae5b-ba6267d2cb5c",
            "9ab7c0c0-7afa-4c4a-8ac5-b749beab1ca5",
            "4e042002-8444-4d9d-a639-fe4f4cfeee9f",
            "3c41616a-37e3-48f7-900d-8ff113695f9d",
            "11510929-cca5-4521-a5bb-456d38d11bde",
            "c7a4ae87-61cc-4ca8-a73c-abee1a574852",
            "81eb61fb-977e-42e6-bc09-400cb364bb7d",
            "d606878f-c45d-40de-8335-104254f0333f",
            "2067d1a8-8c36-424e-a21e-41303b3f03b5",
            "bb3fe718-aa8a-4a5a-b387-0189ce43795d",
            "8612787e-392f-4d2c-94d1-7d4c1260fe43",
            "975490e7-8095-4ee7-a85e-2c68d159dbe2",
            "9ca7d7d4-e5a3-47f3-b039-f55a13c6ef23",
            "f0e64a47-a0c5-4c19-909e-87c9e0c36d69",
            "739afc84-a5e6-4a56-b9eb-bcb08dadeb0d",
            "a6f8b84b-c89d-4c40-a713-7a1c965a25b7",
            "3756bd01-3b8a-458e-b785-f0dba85a8a9e",
            "b4725242-578f-4ba7-a010-529998458070",
            "374fac95-2bdb-4156-b3a4-54607a121f44",
            "2e4e41a6-270f-42df-a3ae-86b11f64c97b",
            "7262c8e2-339d-414f-95b2-749f529594ba",
            "0767cdf7-815e-49c7-afa2-ce8689ac6e67",
            "abf8d9d8-fe40-4d5e-9848-c3c2adfd713f",
            "4d8cb7b4-a962-4849-9ab7-def798833d5a",
            "12073d1c-33e2-46b1-9f8f-4cd326b83e3c",
            "2dfd615b-8457-49d1-bb6c-6404bf712cb3",
            "35473fb9-db01-47ea-8c0a-17e5f5303d0b",
            "6c051799-3ba8-4c9b-9df5-1fe4170d5895",
            "a971612b-a01b-48b1-abbf-346ee8d5cd94",
            "18640e57-7b84-4866-bf9d-c445db1a3ed0",
            "2349789d-f11c-4ef1-a37b-00f2ac873a40",
            "6d59c4ca-11a2-4983-a113-b76656a32c23",
            "cc436aab-da13-43bc-ba76-1f112a64b871",
            "abb43bb3-f23f-4f54-9f8b-4fe0ee412e97",
            "fe3968de-1d17-469e-b1cf-124617465c8f",
            "f560d1ca-d2c8-4d4e-b019-996ffa60839c"
    };

    public ParallelDataSimulator(RestClient.Builder restClientBuilder) {
        this.executorService = Executors.newCachedThreadPool();
        this.restClient = restClientBuilder.build();
    }

    @Override
    public void run(String... args) throws Exception {
        log.info("ParallelDataSimulator started...");
        ((ThreadPoolExecutor) executorService).setCorePoolSize(parallelThreads);
    }

    @Scheduled(fixedRateString = "${simulation.interval-ms}")
    public void sendMockData() {
        // Implement parallel threaded mock data transmission
        int batchSize = requestsPerInterval / parallelThreads;
        int remainder = requestsPerInterval % parallelThreads;

        for (int i = 0; i < parallelThreads; i++) {
            int requestsForThread = batchSize + (i < remainder ? 1 : 0);

            executorService.submit(() -> {
                for (int j = 0; j < requestsForThread; j++) {
                    EnergyUsageDto dto = EnergyUsageDto.builder()
                            .deviceId(UUID.fromString(deviceIds[random.nextInt(deviceIds.length)]))
                            .energyConsumed(Math.round(random.nextDouble(0.0, 10.0) * 100.0) / 100.0)
                            .timestamp(LocalDateTime.now()
                                    .atZone(ZoneId.systemDefault()).toInstant())
                            .build();

                    try {
                        restClient.post()
                                .uri(ingestionEndpoint)
                                .contentType(MediaType.APPLICATION_JSON)
                                .body(dto)
                                .retrieve()
                                .toBodilessEntity();

                        log.info("Sent mock data: {}", dto);
                    } catch (Exception e) {
                        log.error("Failed to send data: {}", e.getMessage());
                    }
                }
            });
        }
    }

    @PreDestroy
    public void shutdown() {
        executorService.shutdown();
        log.info("ParallelDataSimulator shut down...");
    }
}
