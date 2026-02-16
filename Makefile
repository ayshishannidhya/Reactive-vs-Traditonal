package:
	.\gradlew clean build -x test


traditional-efficiency-test:
	java -Xmx4000m -jar ./traditional/build/libs/traditional-0.0.1-SNAPSHOT.jar --efficiency.test=true

reactive-efficiency-test:
	java -Xmx200m -jar ./reactive/build/libs/reactive-0.0.1-SNAPSHOT.jar --efficiency.test=true

traditional-throughput-test:
	java -Xmx1000m -jar ./traditional/build/libs/traditional-0.0.1-SNAPSHOT.jar --throughput.test=true --useVirtualThreadExecutor=false

reactive-throughput-test:
	java -Xmx1000m -jar ./reactive/build/libs/reactive-0.0.1-SNAPSHOT.jar --throughput.test=true
