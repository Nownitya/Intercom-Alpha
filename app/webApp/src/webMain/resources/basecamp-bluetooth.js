(() => {
    const serviceId = "0000180d-0000-1000-8000-00805f9b34fb";
    const characteristicId = "00002a37-0000-1000-8000-00805f9b34fb";
    const decode = new TextDecoder();
    let disconnect = () => {};
    let characteristic;

    globalThis.basecampSupported = () => Boolean(navigator.bluetooth);
    globalThis.basecampDisconnect = () => disconnect();
    globalThis.basecampConnect = async (event) => {
        disconnect();
        let device;
        let active = true;
        const receive = ({ target }) => {
            if (!active || target.value.byteLength < 2) return;
            const bytes = new Uint8Array(target.value.buffer, target.value.byteOffset, target.value.byteLength);
            if (bytes[0] === 1) event("beacon", decode.decode(bytes.subarray(1)));
            if (bytes[0] === 2) event("pong", decode.decode(bytes.subarray(1)));
        };
        const close = () => {
            active = false;
            characteristic?.removeEventListener("characteristicvaluechanged", receive);
            characteristic = undefined;
            device?.removeEventListener("gattserverdisconnected", lost);
            device?.gatt?.disconnect();
        };
        const lost = () => {
            close();
            event("disconnected", "Bluetooth connection lost");
        };
        disconnect = close;
        try {
            device = await navigator.bluetooth.requestDevice({
                filters: [{ manufacturerData: [{ companyIdentifier: 0x0991 }] }],
                optionalServices: [serviceId],
            });
            if (!active) return;
            device.addEventListener("gattserverdisconnected", lost);
            const server = await device.gatt.connect();
            if (!active) { server.disconnect(); return; }
            const service = await server.getPrimaryService(serviceId);
            const selected = await service.getCharacteristic(characteristicId);
            if (!active) return;
            characteristic = selected;
            selected.addEventListener("characteristicvaluechanged", receive);
            await selected.startNotifications();
            if (active) event("connected", "");
        } catch (error) {
            if (!active) return;
            close();
            const denied = ["SecurityError", "NotAllowedError"].includes(error.name);
            event(denied ? "denied" : "disconnected", error.message || "Could not connect");
        }
    };
    globalThis.basecampWrite = async (ping, failed) => {
        try {
            if (!characteristic) throw new Error("Repeater disconnected");
            await characteristic.writeValueWithResponse(new TextEncoder().encode(ping));
        } catch (error) {
            failed(error.message || "Could not send link check");
        }
    };
})();
