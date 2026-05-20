import subprocess
import time
import re

APP_PACKAGE = "com.google.android.youtube"  # Change for Amazon Prime, YouTube, etc.
CAPTURE_DURATION = 60  # Capture time in seconds
PCAP_FILE = "/storage/emulated/0/Download/packet.pcap"

def get_app_ips(package_name):
    """Get active network connections (IP addresses) used by an app."""
    cmd = f"adb shell su -c 'netstat -tunp | grep {package_name}'"
    result = subprocess.run(cmd, shell=True, capture_output=True, text=True)
    print(result.stdout)
    # Updated regex to capture both IPv4 and IPv6 addresses
    ip_pattern = r'\b(?:\d{1,3}(?:\.\d{1,3}){3}|\[?[a-fA-F0-9:]+\]?)\b'
    ip_addresses = set(re.findall(ip_pattern, result.stdout))

    if not ip_addresses:
        print("No active connections found for the app!")
        return None

    print(f"Extracted IPs: {ip_addresses}")
    return ip_addresses

def get_cdn_servers(ips):
    """Check if the extracted IPs belong to known CDNs"""
    cdn_ips = set()
    for ip in ips:
        cmd = f"nslookup {ip}"
        result = subprocess.run(cmd, shell=True, capture_output=True, text=True)
        output = result.stdout.lower()
        print(output)
        if "cloudfront" in output:
            cdn_ips.add(ip)
        elif "akamai" in output or "akamaiedge" in output:
            cdn_ips.add(ip)
        elif "fastly" in output:
            cdn_ips.add(ip)
        elif "google" in output:
            cdn_ips.add(ip)
        elif "llnw" in output:
            cdn_ips.add(ip)    
    print(f"Detected CDN Servers: {cdn_ips}")
    return cdn_ips if cdn_ips else ips  # Use CDN IPs if found, otherwise fallback to all IPs

def capture_network_data(ips, duration):
    """Capture network data using tcpdump for the extracted IPs"""
    ip_filter = " or ".join(f"host {ip}" for ip in ips)
    tcpdump_cmd = f"adb shell su -c 'tcpdump -i any -nn -s 0 -w {PCAP_FILE} {ip_filter}'"

    # Start capturing in the background
    process = subprocess.Popen(tcpdump_cmd, shell=True)
    time.sleep(duration)  # Capture for the given duration

    # Stop tcpdump
    subprocess.run("adb shell su -c 'pkill tcpdump'", shell=True)
    print(f"Capture saved to: {PCAP_FILE}")

    # Pull the file to local system
    subprocess.run(f"adb pull {PCAP_FILE}", shell=True)

def analyze_throughput():
    """Analyze bitrate (bits per second) from the captured pcap"""
    cmd = f"tshark -r video_capture.pcap -q -z io,stat,1"
    result = subprocess.run(cmd, shell=True, capture_output=True, text=True)
    print("Throughput Analysis (Bytes per second):\n", result.stdout)

def analyze_tcp_retransmissions():
    """Count TCP retransmissions from the captured pcap"""
    cmd = f"tshark -r video_capture.pcap -Y 'tcp.analysis.retransmission' | wc -l"
    result = subprocess.run(cmd, shell=True, capture_output=True, text=True)
    retransmissions = result.stdout.strip()
    print(f"TCP Retransmissions: {retransmissions}")

def analyze_packet_loss():
    """Estimate packet loss by counting duplicate ACKs (indicating lost packets)"""
    cmd = f"tshark -r video_capture.pcap -Y 'tcp.analysis.duplicate_ack' | wc -l"
    result = subprocess.run(cmd, shell=True, capture_output=True, text=True)
    packet_loss = result.stdout.strip()
    print(f"Estimated Packet Loss Events: {packet_loss}")

if __name__ == "__main__":
    ips = get_app_ips(APP_PACKAGE)
    if not ips:
        print("Failed to retrieve IPs. Exiting...")
    else:
        print("horray")
        #cdn_ips = get_cdn_servers(ips)  # Detect CDN servers dynamically
        #capture_network_data(cdn_ips, CAPTURE_DURATION)
        #analyze_throughput()
        #analyze_tcp_retransmissions()
        #analyze_packet_loss()
